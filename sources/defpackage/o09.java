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
public class o09 extends gf9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public n09[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public rz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public o09(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (xi7.s1(i).N3() && !njc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && xi7.s1(i).G0.get(i2, -1) == -1) {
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

    public static n09[] I(final e eVar) {
        n09 n09Var;
        n09 n09Var2;
        n09 n09Var3;
        n09 n09Var4;
        n09 n09Var5;
        n09 n09Var6;
        n09 n09Var7;
        n09 n09Var8;
        n09 n09Var9;
        n09 n09Var10;
        n09 n09Var11;
        n09 n09Var12;
        n09 n09Var13;
        n09 n09Var14;
        int i;
        n09 n09Var15;
        n09 n09Var16;
        n09 n09Var17;
        n09 n09Var18;
        n09 n09Var19;
        n09 n09Var20;
        int i2;
        n09 n09Var21;
        n09 n09Var22;
        n09 n09Var23;
        final int currentAccount = eVar.getCurrentAccount();
        n09 n09Var24 = new n09(500, kh6.L0(2131751222), 0, new rz8(eVar, eVar.getResourceProvider(), (byte) 1));
        n09 n09Var25 = new n09(501, kh6.L0(2131752511), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var25.h = "tg://settings/edit/change-number";
        n09 n09Var26 = new n09(502, kh6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var26.h = "tg://settings/edit/add-account";
        n09 n09Var27 = new n09(1, kh6.L0(2131747588), 2131232272, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var27.h = "tg://settings/notifications";
        n09 n09Var28 = new n09(2, kh6.L0(2131747544), kh6.L0(2131747588), 2131232272, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var28.h = "tg://settings/notifications/private-chats";
        n09 n09Var29 = new n09(3, kh6.L0(2131747573), kh6.L0(2131747588), 2131232272, new jx1(eVar, (byte) 10));
        n09Var29.h = "tg://settings/notifications/groups";
        n09 n09Var30 = new n09(4, kh6.L0(2131747587), kh6.L0(2131747588), 2131232272, new jx1(eVar, (byte) 22));
        n09Var30.h = "tg://settings/notifications/channels";
        n09 n09Var31 = new n09(5, kh6.L0(2131742864), "callsSectionRow", kh6.L0(2131747588), 2131232272, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var32 = new n09(6, kh6.L0(2131753718), "badgeNumberSection", kh6.L0(2131747588), 2131232272, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var33 = new n09(7, kh6.L0(2131748957), "inappSectionRow", kh6.L0(2131747588), 2131232272, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var34 = new n09(8, kh6.L0(2131751748), "contactJoinedRow", kh6.L0(2131747588), 2131232272, new jx1(eVar, (byte) 27));
        n09Var34.h = "tg://settings/notifications/new-contacts";
        n09 n09Var35 = new n09(9, kh6.L0(2131746894), "pinnedMessageRow", kh6.L0(2131747588), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var35.h = "tg://settings/notifications/pinned-messages";
        n09 n09Var36 = new n09(10, kh6.L0(2131745775), "resetNotificationsRow", kh6.L0(2131747588), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var36.h = "tg://settings/notifications/reset";
        n09 n09Var37 = new n09(11, kh6.L0(2131747542), "notificationsServiceRow", kh6.L0(2131747588), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var38 = new n09(12, kh6.L0(2131747541), "notificationsServiceConnectionRow", kh6.L0(2131747588), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var39 = new n09(13, kh6.L0(2131745939), "repeatRow", kh6.L0(2131747588), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var40 = new n09(100, kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var40.h = "tg://settings/privacy";
        n09 n09Var41 = new n09(109, kh6.L0(2131743526), kh6.L0(2131746439), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var41.h = "tg://settings/privacy/2sv";
        n09 n09Var42 = new n09(124, kh6.L0(2131753835), kh6.L0(2131746439), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (njc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            return;
                        }
                        return;
                    default:
                        if (!njc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = kh6.M0(2131746423, null);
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
        n09Var42.h = "tg://settings/privacy/auto-delete";
        n09 n09Var43 = new n09(108, kh6.L0(2131747323), kh6.L0(2131746439), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var43.h = "tg://settings/privacy/passcode";
        n09 n09Var44 = null;
        if (bna.h1) {
            n09Var = n09Var41;
            n09Var2 = new n09(125, kh6.L0(2131751160), "emailLoginRow", kh6.L0(2131746439), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.b0(360928);
                            je6Var.a0(32768);
                            return;
                        case 1:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.a0(1024);
                            return;
                        case 4:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(2048);
                            return;
                        case 5:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            while (true) {
                                ArrayList arrayList = je6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((de6) arrayList.get(i3)).f) {
                                        je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 11:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(3);
                            je6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            xv8 xv8Var = new xv8();
                            xv8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(xv8Var);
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
            n09Var2.h = "tg://settings/privacy/login-email";
        } else {
            n09Var = n09Var41;
            n09Var2 = null;
        }
        n09 n09Var45 = new n09(101, kh6.L0(2131753666), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var45.h = "tg://settings/privacy/blocked";
        n09 n09Var46 = new n09(110, kh6.L0(2131745215), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var46.h = "tg://settings/devices";
        n09 n09Var47 = new n09(105, kh6.L0(2131746458), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var47.h = "tg://settings/privacy/phone-number/";
        n09 n09Var48 = new n09(102, kh6.L0(2131746483), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var48.h = "tg://settings/privacy/last-seen";
        n09 n09Var49 = new n09(103, kh6.L0(2131746445), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var49.h = "tg://settings/privacy/profile-photos";
        n09 n09Var50 = new n09(104, kh6.L0(2131746505), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var50.h = "tg://settings/privacy/forwards";
        n09 n09Var51 = new n09(122, kh6.L0(2131746468), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var51.h = "tg://settings/privacy/calls/p2p";
        n09 n09Var52 = new n09(106, kh6.L0(2131752570), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var52.h = "tg://settings/privacy/calls";
        n09 n09Var53 = new n09(107, kh6.L0(2131746485), kh6.L0(2131746439), 2131232365, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var53.h = "tg://settings/privacy/invites";
        n09 n09Var54 = new n09(123, kh6.L0(2131746426), kh6.L0(2131746439), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (njc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            return;
                        }
                        return;
                    default:
                        if (!njc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = kh6.M0(2131746423, null);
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
        n09Var54.h = "tg://settings/privacy/voice";
        if (xi7.s1(currentAccount).n4.W0.f()) {
            n09Var3 = n09Var54;
            n09Var4 = new n09(121, kh6.L0(2131754156), "newChatsRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                            eVar2.presentFragment(new i81());
                            return;
                        case 19:
                            eVar2.presentFragment(new i81());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new i81());
                            return;
                        case 22:
                            eVar2.presentFragment(new i81());
                            return;
                        case 23:
                            eVar2.presentFragment(new jb3());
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
                            if (njc.h(i3).o()) {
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
            n09Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            n09Var3 = n09Var54;
            n09Var4 = null;
        }
        n09 n09Var55 = new n09(112, kh6.L0(2131751554), "deleteAccountRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var55.h = "tg://settings/privacy/self-destruct";
        n09 n09Var56 = new n09(113, kh6.L0(2131746465), "paymentsClearRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        n09 n09Var57 = new n09(114, kh6.L0(2131742402), kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var57.h = "tg://settings/privacy/active-websites";
        n09 n09Var58 = new n09(115, kh6.L0(2131743882), "contactsDeleteRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        n09 n09Var59 = new n09(116, kh6.L0(2131743884), "contactsSyncRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        n09 n09Var60 = new n09(117, kh6.L0(2131743998), "contactsSuggestRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        n09 n09Var61 = new n09(118, kh6.L0(2131748424), "secretMapRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var61.h = "tg://settings/privacy/data-settings/map-provider";
        n09 n09Var62 = new n09(119, kh6.L0(2131745348), "secretWebpageRow", kh6.L0(2131746439), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var62.h = "tg://settings/privacy/data-settings/link-previews";
        n09 n09Var63 = new n09(120, kh6.L0(2131751413), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var63.h = "tg://settings/devices";
        n09 n09Var64 = new n09(121, kh6.L0(2131743794), "terminateAllSessionsRow", kh6.L0(2131751413), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var64.h = "tg://settings/devices/terminate-sessions";
        n09 n09Var65 = new n09(122, kh6.L0(2131748652), kh6.L0(2131751413), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var65.h = "tg://settings/devices/link-desktop";
        n09 n09Var66 = new n09(200, kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var66.h = "tg://settings/privacy/data-settings";
        n09 n09Var67 = new n09(201, kh6.L0(2131751634), "usageSectionRow", kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var68 = new n09(202, kh6.L0(2131744406), kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var68.h = "tg://settings/data/storage";
        n09 n09Var69 = new n09(203, kh6.L0(2131748798), "keepMediaRow", kh6.L0(2131751635), kh6.L0(2131744406), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var70 = new n09(204, kh6.L0(2131752033), "cacheRow", kh6.L0(2131751635), kh6.L0(2131744406), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var71 = new n09(205, kh6.L0(2131748509), "databaseRow", kh6.L0(2131751635), kh6.L0(2131744406), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var72 = new n09(206, kh6.L0(2131748033), kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var72.h = "tg://settings/data/usage";
        n09 n09Var73 = new n09(207, kh6.L0(2131753752), "mediaDownloadSectionRow", kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var74 = new n09(208, kh6.L0(2131742375), kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var75 = new n09(209, kh6.L0(2131742377), kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var76 = new n09(210, kh6.L0(2131742376), kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var77 = new n09(211, kh6.L0(2131745774), "resetDownloadRow", kh6.L0(2131751635), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var77.h = "tg://settings/data/auto-download/reset";
        n09 n09Var78 = new n09(215, kh6.L0(2131744024), "streamSectionRow", kh6.L0(2131751635), 2131232032, new m09(eVar, (byte) 0));
        n09 n09Var79 = new n09(216, kh6.L0(2131751102), "enableStreamRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 6));
        n09 n09Var80 = new n09(217, kh6.L0(2131752570), "callsSectionRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 7));
        n09 n09Var81 = new n09(218, kh6.L0(2131742814), "useLessDataForCallsRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 8));
        n09Var81.h = "tg://settings/data/use-less-data";
        n09 n09Var82 = new n09(219, kh6.L0(2131742843), "quickRepliesRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 9));
        n09 n09Var83 = new n09(220, kh6.L0(2131746267), kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 11));
        n09Var83.h = "tg://settings/data/proxy";
        n09 n09Var84 = new n09(111, kh6.L0(2131746509), "clearDraftsRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 12));
        n09Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        n09 n09Var85 = new n09(222, kh6.L0(2131745593), "saveToGallerySectionRow", kh6.L0(2131751635), 2131232032, new jx1(eVar, (byte) 13));
        n09 n09Var86 = new n09(223, kh6.L0(2131745583), "saveToGalleryPeerRow", kh6.L0(2131751635), kh6.L0(2131745593), 2131232032, new jx1(eVar, (byte) 14));
        n09Var86.h = "tg://settings/data/save-to-photos/chats";
        n09 n09Var87 = new n09(224, kh6.L0(2131745590), "saveToGalleryGroupsRow", kh6.L0(2131751635), kh6.L0(2131745593), 2131232032, new jx1(eVar, (byte) 15));
        n09Var87.h = "tg://settings/data/save-to-photos/groups";
        n09 n09Var88 = new n09(225, kh6.L0(2131745592), "saveToGalleryChannelsRow", kh6.L0(2131751635), kh6.L0(2131745593), 2131232032, new jx1(eVar, (byte) 17));
        n09Var88.h = "tg://settings/data/save-to-photos/channels";
        n09 n09Var89 = new n09(300, kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 18));
        n09Var89.h = "tg://settings/appearance/themes";
        n09 n09Var90 = new n09(301, kh6.L0(2131743777), "textSizeHeaderRow", kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 19));
        n09Var90.h = "tg://settings/appearance/text-size";
        n09 n09Var91 = new n09(302, kh6.L0(2131752524), kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 20));
        n09Var91.h = "tg://settings/appearance/wallpapers";
        n09 n09Var92 = new n09(303, kh6.L0(2131745202), null, kh6.L0(2131752168), kh6.L0(2131752202), 2131232034, new jx1(eVar, (byte) 21));
        n09 n09Var93 = new n09(304, kh6.L0(2131745771), "resetRow", kh6.L0(2131752168), kh6.L0(2131752202), 2131232034, new jx1(eVar, (byte) 23));
        n09 n09Var94 = new n09(306, kh6.L0(2131751969), "themeHeaderRow", kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 24));
        n09 n09Var95 = new n09(319, kh6.L0(2131752852), null, kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 25));
        n09 n09Var96 = new n09(320, kh6.L0(2131751670), "createNewThemeRow", kh6.L0(2131752168), kh6.L0(2131752852), 2131232034, new jx1(eVar, (byte) 26));
        n09Var96.h = "tg://settings/appearance/themes/create";
        n09 n09Var97 = new n09(321, kh6.L0(2131752814), "bubbleRadiusHeaderRow", kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 28));
        n09Var97.h = "tg://settings/appearance/message-corners";
        n09 n09Var98 = new n09(322, kh6.L0(2131752183), "chatListHeaderRow", kh6.L0(2131752168), 2131232034, new jx1(eVar, (byte) 29));
        n09 n09Var99 = new n09(323, kh6.L0(2131752180), "swipeGestureHeaderRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var100 = new n09(324, kh6.L0(2131754225), "appIconHeaderRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var100.h = "tg://settings/appearance/app-icon";
        n09 n09Var101 = new n09(305, kh6.L0(2131753769), kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var102 = new n09(328, kh6.L0(2131747919), "nextMediaTapRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var102.h = "tg://settings/appearance/tap-for-next-media";
        n09 n09Var103 = new n09(327, kh6.L0(2131746093), "raiseToListenRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var103.h = "tg://settings/data/raise-to-listen";
        n09 n09Var104 = new n09(310, kh6.L0(2131746091), "raiseToSpeakRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var104.h = "tg://settings/data/raise-to-speak";
        n09 n09Var105 = new n09(326, kh6.L0(2131747098), "pauseOnMediaRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var105.h = "tg://settings/data/pause-music";
        n09 n09Var106 = new n09(325, kh6.L0(2131748174), "bluetoothScoRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var107 = new n09(308, kh6.L0(2131751396), "directShareRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var108 = new n09(311, kh6.L0(2131745296), "sendByEnterRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var109 = new n09(318, kh6.L0(2131751325), "distanceRow", kh6.L0(2131752168), 2131232034, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var110 = new n09(1000, kh6.L0(2131744894), kh6.L0(2131752168), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var111 = new n09(1001, kh6.L0(2131744891), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var112 = new n09(1002, kh6.L0(2131744925), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var113 = new n09(1003, kh6.L0(2131744899), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var114 = new n09(1004, kh6.L0(2131744907), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var115 = new n09(1005, kh6.L0(2131744926), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var116 = new n09(1006, kh6.L0(2131744924), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var117 = new n09(1007, kh6.L0(2131744868), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var118 = new n09(1008, kh6.L0(2131744866), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var119 = new n09(1009, kh6.L0(2131744870), null, kh6.L0(2131752168), kh6.L0(2131744894), 2131232047, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var120 = new n09(600, kh6.L0(2131744447), 2131232048, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var120.h = "tg://settings/appearance/stickers-and-emoji";
        n09 n09Var121 = new n09(601, kh6.L0(2131743988), "suggestRow", kh6.L0(2131744447), 2131232048, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var122 = new n09(602, kh6.L0(2131750791), "featuredStickersHeaderRow", kh6.L0(2131744447), 2131232048, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09 n09Var123 = new n09(603, kh6.L0(2131748414), null, kh6.L0(2131744447), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var124 = new n09(604, kh6.L0(2131754113), null, kh6.L0(2131744447), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        n09 n09Var125 = new n09(605, kh6.L0(2131754118), null, kh6.L0(2131744447), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var126 = new n09(606, kh6.L0(2131748769), "largeEmojiRow", kh6.L0(2131744447), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        n09 n09Var127 = new n09(607, kh6.L0(2131748457), null, kh6.L0(2131746734), kh6.L0(2131748585), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var128 = new n09(608, kh6.L0(2131751154), null, kh6.L0(2131744447), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        n09 n09Var129 = new n09(609, kh6.L0(2131744002), "suggestAnimatedEmojiRow", kh6.L0(2131744447), kh6.L0(2131751154), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        n09 n09Var130 = new n09(610, kh6.L0(2131750793), "featuredStickersHeaderRow", kh6.L0(2131744447), kh6.L0(2131751154), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                        if (njc.h(i3).o()) {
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
        n09 n09Var131 = new n09(611, kh6.L0(2131751308), null, kh6.L0(2131744447), 2131232048, new m09(eVar, (byte) 1));
        n09Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        n09 n09Var132 = new n09(700, kh6.L0(2131750649), null, 2131232036, new jx1(eVar, (byte) 16));
        n09Var132.h = "tg://settings/folders";
        n09 n09Var133 = new n09(701, kh6.L0(2131751674), "createFilterRow", kh6.L0(2131750649), 2131232036, new Runnable() {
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
                        op9.o(0, eVar2);
                        return;
                    case 2:
                        op9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        return;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        return;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        return;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        return;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        return;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                }
            }
        });
        n09Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            n09Var5 = n09Var133;
            n09Var6 = n09Var124;
            n09Var7 = n09Var126;
            n09Var8 = n09Var128;
            n09Var9 = new n09(800, kh6.L0(2131743817), 2131232372, new Runnable() {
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
                            op9.o(0, eVar2);
                            return;
                        case 2:
                            op9.o(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 14:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 15:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            fxa fxaVar = new fxa();
                            fxaVar.s = (byte) 6;
                            fxaVar.g0();
                            eVar2.presentFragment(fxaVar);
                            return;
                        case 18:
                            fxa fxaVar2 = new fxa();
                            fxaVar2.s = (byte) 2;
                            fxaVar2.g0();
                            eVar2.presentFragment(fxaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            fxa fxaVar3 = new fxa();
                            fxaVar3.s = (byte) 1;
                            fxaVar3.g0();
                            eVar2.presentFragment(fxaVar3);
                            return;
                        case 21:
                            fxa fxaVar4 = new fxa();
                            fxaVar4.s = (byte) 4;
                            fxaVar4.g0();
                            eVar2.presentFragment(fxaVar4);
                            return;
                        case 22:
                            fxa fxaVar5 = new fxa();
                            fxaVar5.s = (byte) 3;
                            fxaVar5.g0();
                            eVar2.presentFragment(fxaVar5);
                            return;
                        case 23:
                            fxa fxaVar6 = new fxa();
                            fxaVar6.s = (byte) 10;
                            fxaVar6.g0();
                            eVar2.presentFragment(fxaVar6);
                            return;
                        case 24:
                            fxa fxaVar7 = new fxa();
                            fxaVar7.s = (byte) 11;
                            fxaVar7.g0();
                            eVar2.presentFragment(fxaVar7);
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
                            ys8 ys8Var = new ys8(eVar2, 0, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                    }
                }
            });
        } else {
            n09Var5 = n09Var133;
            n09Var6 = n09Var124;
            n09Var7 = n09Var126;
            n09Var8 = n09Var128;
            n09Var9 = null;
        }
        if (F(currentAccount, 0)) {
            n09Var10 = new n09(801, kh6.L0(2131746666), kh6.L0(2131743817), 2131232372, new Runnable() {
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
                            op9.o(0, eVar2);
                            return;
                        case 2:
                            op9.o(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 14:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 15:
                            eVar2.presentFragment(new fxa());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            fxa fxaVar = new fxa();
                            fxaVar.s = (byte) 6;
                            fxaVar.g0();
                            eVar2.presentFragment(fxaVar);
                            return;
                        case 18:
                            fxa fxaVar2 = new fxa();
                            fxaVar2.s = (byte) 2;
                            fxaVar2.g0();
                            eVar2.presentFragment(fxaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            fxa fxaVar3 = new fxa();
                            fxaVar3.s = (byte) 1;
                            fxaVar3.g0();
                            eVar2.presentFragment(fxaVar3);
                            return;
                        case 21:
                            fxa fxaVar4 = new fxa();
                            fxaVar4.s = (byte) 4;
                            fxaVar4.g0();
                            eVar2.presentFragment(fxaVar4);
                            return;
                        case 22:
                            fxa fxaVar5 = new fxa();
                            fxaVar5.s = (byte) 3;
                            fxaVar5.g0();
                            eVar2.presentFragment(fxaVar5);
                            return;
                        case 23:
                            fxa fxaVar6 = new fxa();
                            fxaVar6.s = (byte) 10;
                            fxaVar6.g0();
                            eVar2.presentFragment(fxaVar6);
                            return;
                        case 24:
                            fxa fxaVar7 = new fxa();
                            fxaVar7.s = (byte) 11;
                            fxaVar7.g0();
                            eVar2.presentFragment(fxaVar7);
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
                            ys8 ys8Var = new ys8(eVar2, 0, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                    }
                }
            });
        } else {
            n09Var10 = null;
        }
        if (F(currentAccount, 11)) {
            n09Var11 = new n09(802, kh6.L0(2131746675), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var11 = null;
        }
        if (F(currentAccount, 1)) {
            n09Var12 = new n09(803, kh6.L0(2131746632), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var12 = null;
        }
        if (F(currentAccount, 2)) {
            n09Var13 = new n09(804, kh6.L0(2131746680), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var13 = null;
        }
        if (F(currentAccount, 8)) {
            n09Var14 = new n09(805, kh6.L0(2131746630), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var14 = null;
        }
        if (F(currentAccount, 3)) {
            i = 4;
            n09Var15 = new n09(806, kh6.L0(2131746660), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i = 4;
            n09Var15 = null;
        }
        if (F(currentAccount, i)) {
            n09Var16 = new n09(807, kh6.L0(2131746651), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var16 = null;
        }
        if (F(currentAccount, 5)) {
            n09Var17 = new n09(808, kh6.L0(2131746644), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var17 = null;
        }
        if (F(currentAccount, 9)) {
            n09Var18 = new n09(809, kh6.L0(2131746693), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var18 = null;
        }
        if (F(currentAccount, 6)) {
            n09Var19 = new n09(810, kh6.L0(2131746655), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var19 = null;
        }
        if (F(currentAccount, 7)) {
            n09Var20 = new n09(811, kh6.L0(2131746690), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var20 = null;
        }
        if (F(currentAccount, 10)) {
            i2 = 12;
            n09Var21 = new n09(812, kh6.L0(2131746688), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i2 = 12;
            n09Var21 = null;
        }
        if (F(currentAccount, i2)) {
            n09Var22 = new n09(813, kh6.L0(2131746672), kh6.L0(2131743817), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var22 = null;
        }
        n09 n09Var134 = new n09(900, kh6.L0(2131746734), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var134.h = "tg://settings/power-saving";
        n09 n09Var135 = new n09(901, kh6.L0(2131748585), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var135.h = "tg://settings/power-saving/stickers";
        n09 n09Var136 = new n09(902, kh6.L0(2131748597), null, kh6.L0(2131746734), kh6.L0(2131748585), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var137 = new n09(903, kh6.L0(2131748599), null, kh6.L0(2131746734), kh6.L0(2131748585), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var138 = new n09(904, kh6.L0(2131748590), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var138.h = "tg://settings/power-saving/emoji";
        n09 n09Var139 = new n09(905, kh6.L0(2131748597), null, kh6.L0(2131746734), kh6.L0(2131748590), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var140 = new n09(906, kh6.L0(2131748596), null, kh6.L0(2131746734), kh6.L0(2131748590), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var141 = new n09(907, kh6.L0(2131748599), null, kh6.L0(2131746734), kh6.L0(2131748590), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var142 = new n09(908, kh6.L0(2131748591), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var142.h = "tg://settings/power-saving/effects";
        n09 n09Var143 = new n09(909, kh6.L0(2131748594), null, kh6.L0(2131746734), kh6.L0(2131748591), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09Var143.h = "tg://settings/power-saving/background";
        n09 n09Var144 = new n09(910, kh6.L0(2131748582), null, kh6.L0(2131746734), kh6.L0(2131748591), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        n09 n09Var145 = new n09(911, kh6.L0(2131748586), null, kh6.L0(2131746734), kh6.L0(2131748591), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        return;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        return;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        return;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        return;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        return;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        return;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        return;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        return;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        return;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new je6());
                        return;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        return;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        return;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        return;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        return;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        return;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        return;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        return;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        return;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        return;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        return;
                }
            }
        });
        if (bna.e()) {
            n09Var23 = new n09(326, kh6.L0(2131748593), null, kh6.L0(2131746734), kh6.L0(2131748591), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            return;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            return;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            return;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            return;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            return;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            return;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            return;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            return;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            return;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new je6());
                            return;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            return;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            return;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            return;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            return;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            return;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            return;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            return;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            return;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            return;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            n09Var23 = null;
        }
        n09 n09Var146 = new n09(912, kh6.L0(2131748587), null, kh6.L0(2131746734), kh6.L0(2131748591), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var147 = new n09(913, kh6.L0(2131748592), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var147.h = "tg://settings/power-saving/call-animations";
        n09 n09Var148 = new n09(214, kh6.L0(2131748595), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var148.h = "tg://settings/power-saving/videos";
        n09 n09Var149 = new n09(213, kh6.L0(2131748598), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var149.h = "tg://settings/power-saving/gifs";
        n09 n09Var150 = new n09(914, kh6.L0(2131748581), kh6.L0(2131746734), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var150.h = "tg://settings/power-saving/transitions";
        n09 n09Var151 = new n09(400, kh6.L0(2131748792), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var151.h = "tg://settings/language";
        n09 n09Var152 = new n09(405, kh6.L0(2131744991), kh6.L0(2131748792), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var152.h = "tg://settings/language/show-button";
        if (xi7.s1(currentAccount).l4.s()) {
            n09 n09Var153 = new n09(406, kh6.L0(2131751316), kh6.L0(2131748792), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.b0(360928);
                            je6Var.a0(32768);
                            return;
                        case 1:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.a0(1024);
                            return;
                        case 4:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(2048);
                            return;
                        case 5:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            while (true) {
                                ArrayList arrayList = je6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((de6) arrayList.get(i3)).f) {
                                        je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 11:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(3);
                            je6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            xv8 xv8Var = new xv8();
                            xv8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(xv8Var);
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
            n09Var153.h = "tg://settings/language/do-not-translate";
            n09Var44 = n09Var153;
        }
        n09 n09Var154 = new n09(402, kh6.L0(2131753971), kh6.L0(2131745143), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var154.h = "tg://settings/ask-question";
        n09 n09Var155 = new n09(403, kh6.L0(2131743828), kh6.L0(2131745143), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var155.h = "tg://settings/faq";
        n09 n09Var156 = new n09(404, kh6.L0(2131746451), kh6.L0(2131745143), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        return;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        return;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        return;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((de6) arrayList.get(i3)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var156.h = "tg://settings/privacy-policy";
        return new n09[]{n09Var24, n09Var25, n09Var26, n09Var27, n09Var28, n09Var29, n09Var30, n09Var31, n09Var32, n09Var33, n09Var34, n09Var35, n09Var36, n09Var37, n09Var38, n09Var39, n09Var40, n09Var, n09Var42, n09Var43, n09Var2, n09Var45, n09Var46, n09Var47, n09Var48, n09Var49, n09Var50, n09Var51, n09Var52, n09Var53, n09Var3, n09Var4, n09Var55, n09Var56, n09Var57, n09Var58, n09Var59, n09Var60, n09Var61, n09Var62, n09Var63, n09Var64, n09Var65, n09Var66, n09Var67, n09Var68, n09Var69, n09Var70, n09Var71, n09Var72, n09Var73, n09Var74, n09Var75, n09Var76, n09Var77, n09Var78, n09Var79, n09Var80, n09Var81, n09Var82, n09Var83, n09Var84, n09Var85, n09Var86, n09Var87, n09Var88, n09Var89, n09Var90, n09Var91, n09Var92, n09Var93, n09Var94, n09Var95, n09Var96, n09Var97, n09Var98, n09Var99, n09Var100, n09Var101, n09Var102, n09Var103, n09Var104, n09Var105, n09Var106, n09Var107, n09Var108, n09Var109, n09Var110, n09Var111, n09Var112, n09Var113, n09Var114, n09Var115, n09Var116, n09Var117, n09Var118, n09Var119, n09Var120, n09Var121, n09Var122, n09Var123, n09Var6, n09Var125, n09Var7, n09Var127, n09Var8, n09Var129, n09Var130, n09Var131, n09Var132, n09Var5, n09Var9, n09Var10, n09Var11, n09Var12, n09Var13, n09Var14, n09Var15, n09Var16, n09Var17, n09Var18, n09Var19, n09Var20, n09Var21, n09Var22, n09Var134, n09Var135, n09Var136, n09Var137, n09Var138, n09Var139, n09Var140, n09Var141, n09Var142, n09Var143, n09Var144, n09Var145, n09Var23, n09Var146, n09Var147, n09Var148, n09Var149, n09Var150, n09Var151, n09Var152, n09Var44, n09Var154, n09Var155, n09Var156};
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
            bh4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof n09) {
                ((n09) obj2).g = i;
            } else if (obj2 instanceof ki7) {
                ((ki7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        xi7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = xi7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(xi7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = kh6.M0(2131743826, null);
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
                    ((ProfileActivity) this.e).P.d.setText(kh6.M0(2131745141, null));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
            f();
            return;
        }
        dr3 dr3Var = Utilities.g;
        rz8 rz8Var = new rz8(this, str, (byte) 3);
        this.y = rz8Var;
        dr3Var.c(rz8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        n09 n09Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            n09[] n09VarArr = this.c;
            if (i >= n09VarArr.length) {
                break;
            }
            n09 n09Var2 = n09VarArr[i];
            if (n09Var2 != null) {
                hashMap.put(Integer.valueOf(n09Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = xi7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ki7 ki7Var = new ki7(readString, strArr, serializedData.readString(false));
                        ki7Var.d = readInt32;
                        arrayList.add(ki7Var);
                    } else if (readInt322 == 1 && (n09Var = (n09) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, n09Var.f)) {
                        n09Var.g = readInt32;
                        arrayList.add(n09Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new bs7(this, (byte) 11));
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        n09 n09Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((zk5) view).setText(kh6.M0(2131745133, null));
                    return;
                }
                return;
            }
            ((bb5) view).setText(kh6.M0(2131745146, null));
            return;
        }
        eka ekaVar = (eka) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                n09 n09Var2 = (n09) arrayList.get(i);
                if (i > 0) {
                    n09Var = (n09) this.r.get(i - 1);
                }
                if (n09Var != null && n09Var.e == n09Var2.e) {
                    i2 = 0;
                } else {
                    i2 = n09Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = n09Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                ekaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int j = lu2.j(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + j);
            String[] strArr2 = ((ki7) this.s.get(j)).b;
            if (j < this.r.size() - 1) {
                z2 = true;
            }
            ekaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof n09) {
                n09 n09Var3 = (n09) obj;
                String str = n09Var3.a;
                String[] strArr3 = n09Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                ekaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof ki7) {
                ki7 ki7Var = (ki7) obj;
                String str2 = ki7Var.a;
                String[] strArr4 = ki7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                ekaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int j2 = lu2.j(1, i, arrayList2);
        ki7 ki7Var2 = (ki7) this.d.get(j2);
        String str3 = ki7Var2.a;
        String[] strArr5 = ki7Var2.b;
        if (j2 < arrayList2.size() - 1) {
            z2 = true;
        }
        ekaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ekaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                ekaVar = new zk5(context, 16);
            } else {
                ekaVar = new bb5(context, null);
            }
        } else {
            ekaVar = new eka(context);
        }
        ekaVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(ekaVar);
    }
}
