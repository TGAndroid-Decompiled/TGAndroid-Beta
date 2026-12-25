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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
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
public class r89 extends tn9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public q89[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public x39 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public r89(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (cq7.w1(i).S3() && !yuc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && cq7.w1(i).J0.get(i2, -1) == -1) {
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

    public static q89[] I(final e eVar) {
        q89 q89Var;
        q89 q89Var2;
        q89 q89Var3;
        q89 q89Var4;
        q89 q89Var5;
        q89 q89Var6;
        q89 q89Var7;
        q89 q89Var8;
        q89 q89Var9;
        q89 q89Var10;
        int i;
        q89 q89Var11;
        int i2;
        q89 q89Var12;
        q89 q89Var13;
        q89 q89Var14;
        q89 q89Var15;
        q89 q89Var16;
        q89 q89Var17;
        q89 q89Var18;
        q89 q89Var19;
        q89 q89Var20;
        q89 q89Var21;
        q89 q89Var22;
        q89 q89Var23;
        final int currentAccount = eVar.getCurrentAccount();
        q89 q89Var24 = new q89(500, uo6.L0(2131751187), 0, new x39(eVar, eVar.getResourceProvider(), (byte) 16));
        q89 q89Var25 = new q89(501, uo6.L0(2131752480), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var25.h = "tg://settings/edit/change-number";
        q89 q89Var26 = new q89(502, uo6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var26.h = "tg://settings/edit/add-account";
        q89 q89Var27 = new q89(1, uo6.L0(2131747487), 2131232277, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var27.h = "tg://settings/notifications";
        q89 q89Var28 = new q89(2, uo6.L0(2131747443), uo6.L0(2131747487), 2131232277, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var28.h = "tg://settings/notifications/private-chats";
        q89 q89Var29 = new q89(3, uo6.L0(2131747472), uo6.L0(2131747487), 2131232277, new ti0(eVar, (byte) 11));
        q89Var29.h = "tg://settings/notifications/groups";
        q89 q89Var30 = new q89(4, uo6.L0(2131747486), uo6.L0(2131747487), 2131232277, new ti0(eVar, (byte) 23));
        q89Var30.h = "tg://settings/notifications/channels";
        q89 q89Var31 = new q89(5, uo6.L0(2131742724), "callsSectionRow", uo6.L0(2131747487), 2131232277, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var32 = new q89(6, uo6.L0(2131753687), "badgeNumberSection", uo6.L0(2131747487), 2131232277, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var33 = new q89(7, uo6.L0(2131748861), "inappSectionRow", uo6.L0(2131747487), 2131232277, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var34 = new q89(8, uo6.L0(2131751713), "contactJoinedRow", uo6.L0(2131747487), 2131232277, new ti0(eVar, (byte) 28));
        q89Var34.h = "tg://settings/notifications/new-contacts";
        q89 q89Var35 = new q89(9, uo6.L0(2131746792), "pinnedMessageRow", uo6.L0(2131747487), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var35.h = "tg://settings/notifications/pinned-messages";
        q89 q89Var36 = new q89(10, uo6.L0(2131745673), "resetNotificationsRow", uo6.L0(2131747487), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var36.h = "tg://settings/notifications/reset";
        q89 q89Var37 = new q89(11, uo6.L0(2131747441), "notificationsServiceRow", uo6.L0(2131747487), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89 q89Var38 = new q89(12, uo6.L0(2131747440), "notificationsServiceConnectionRow", uo6.L0(2131747487), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89 q89Var39 = new q89(13, uo6.L0(2131745837), "repeatRow", uo6.L0(2131747487), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89 q89Var40 = new q89(100, uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var40.h = "tg://settings/privacy";
        q89 q89Var41 = new q89(109, uo6.L0(2131743387), uo6.L0(2131746337), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var41.h = "tg://settings/privacy/2sv";
        q89 q89Var42 = new q89(124, uo6.L0(2131753804), uo6.L0(2131746337), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (yuc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            return;
                        }
                        return;
                    default:
                        if (!yuc.h(i3).p()) {
                            b61 b0 = b61.b0(eVar2);
                            b0.getClass();
                            b51 b51Var = new b51(b0.X(), null);
                            b51Var.h(2131624362, new String[0]);
                            String M0 = uo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y51(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            b51Var.b.setText(spannableStringBuilder);
                            b51Var.b.setSingleLine(false);
                            b51Var.b.setMaxLines(2);
                            b0.b(b51Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        q89Var42.h = "tg://settings/privacy/auto-delete";
        q89 q89Var43 = new q89(108, uo6.L0(2131747222), uo6.L0(2131746337), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var43.h = "tg://settings/privacy/passcode";
        q89 q89Var44 = null;
        if (xwa.i1) {
            q89Var = q89Var41;
            q89Var2 = new q89(125, uo6.L0(2131751125), "emailLoginRow", uo6.L0(2131746337), 2131232050, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.i0(360928);
                            ul6Var.h0(256);
                            return;
                        case 1:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(360928);
                            ul6Var2.h0(32768);
                            return;
                        case 2:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(1024);
                            return;
                        case 5:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.h0(2048);
                            return;
                        case 6:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            while (true) {
                                ArrayList arrayList = ul6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ol6) arrayList.get(i3)).f) {
                                        ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                            return;
                        case 13:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                            eVar2.presentFragment(PasscodeActivity.v0());
                            return;
                        case 19:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(3);
                            ul6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            a49 a49Var = new a49();
                            a49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(a49Var);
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
            q89Var2.h = "tg://settings/privacy/login-email";
        } else {
            q89Var = q89Var41;
            q89Var2 = null;
        }
        q89 q89Var45 = new q89(101, uo6.L0(2131753635), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var45.h = "tg://settings/privacy/blocked";
        q89 q89Var46 = new q89(110, uo6.L0(2131745107), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var46.h = "tg://settings/devices";
        q89 q89Var47 = new q89(105, uo6.L0(2131746356), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var47.h = "tg://settings/privacy/phone-number/";
        q89 q89Var48 = new q89(102, uo6.L0(2131746381), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var48.h = "tg://settings/privacy/last-seen";
        q89 q89Var49 = new q89(103, uo6.L0(2131746343), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var49.h = "tg://settings/privacy/profile-photos";
        q89 q89Var50 = new q89(104, uo6.L0(2131746403), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var50.h = "tg://settings/privacy/forwards";
        q89 q89Var51 = new q89(122, uo6.L0(2131746366), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var51.h = "tg://settings/privacy/calls/p2p";
        q89 q89Var52 = new q89(106, uo6.L0(2131752539), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var52.h = "tg://settings/privacy/calls";
        q89 q89Var53 = new q89(107, uo6.L0(2131746383), uo6.L0(2131746337), 2131232370, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var53.h = "tg://settings/privacy/invites";
        q89 q89Var54 = new q89(123, uo6.L0(2131746324), uo6.L0(2131746337), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (yuc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            return;
                        }
                        return;
                    default:
                        if (!yuc.h(i3).p()) {
                            b61 b0 = b61.b0(eVar2);
                            b0.getClass();
                            b51 b51Var = new b51(b0.X(), null);
                            b51Var.h(2131624362, new String[0]);
                            String M0 = uo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y51(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            b51Var.b.setText(spannableStringBuilder);
                            b51Var.b.setSingleLine(false);
                            b51Var.b.setMaxLines(2);
                            b0.b(b51Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        q89Var54.h = "tg://settings/privacy/voice";
        if (cq7.w1(currentAccount).r4.a1.f()) {
            q89Var3 = q89Var54;
            q89Var4 = new q89(121, uo6.L0(2131754124), "newChatsRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                            eVar2.presentFragment(new ba1());
                            return;
                        case 20:
                            eVar2.presentFragment(new ba1());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new ba1());
                            return;
                        case 23:
                            eVar2.presentFragment(new ba1());
                            return;
                        case 24:
                            eVar2.presentFragment(new de3());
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
                            if (yuc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new bv6(i3));
                    }
                }
            });
            q89Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            q89Var3 = q89Var54;
            q89Var4 = null;
        }
        q89 q89Var55 = new q89(112, uo6.L0(2131751519), "deleteAccountRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var55.h = "tg://settings/privacy/self-destruct";
        q89 q89Var56 = new q89(113, uo6.L0(2131746363), "paymentsClearRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        q89 q89Var57 = new q89(114, uo6.L0(2131742257), uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var57.h = "tg://settings/privacy/active-websites";
        q89 q89Var58 = new q89(115, uo6.L0(2131743745), "contactsDeleteRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        q89 q89Var59 = new q89(116, uo6.L0(2131743747), "contactsSyncRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        q89 q89Var60 = new q89(117, uo6.L0(2131743861), "contactsSuggestRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        q89 q89Var61 = new q89(118, uo6.L0(2131748328), "secretMapRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var61.h = "tg://settings/privacy/data-settings/map-provider";
        q89 q89Var62 = new q89(119, uo6.L0(2131745246), "secretWebpageRow", uo6.L0(2131746337), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var62.h = "tg://settings/privacy/data-settings/link-previews";
        q89 q89Var63 = new q89(120, uo6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var63.h = "tg://settings/devices";
        q89 q89Var64 = new q89(121, uo6.L0(2131743657), "terminateAllSessionsRow", uo6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var64.h = "tg://settings/devices/terminate-sessions";
        q89 q89Var65 = new q89(122, uo6.L0(2131748556), uo6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var65.h = "tg://settings/devices/link-desktop";
        q89 q89Var66 = new q89(200, uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var66.h = "tg://settings/privacy/data-settings";
        q89 q89Var67 = new q89(201, uo6.L0(2131751599), "usageSectionRow", uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var68 = new q89(202, uo6.L0(2131744269), uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var68.h = "tg://settings/data/storage";
        q89 q89Var69 = new q89(203, uo6.L0(2131748702), "keepMediaRow", uo6.L0(2131751600), uo6.L0(2131744269), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var70 = new q89(204, uo6.L0(2131751998), "cacheRow", uo6.L0(2131751600), uo6.L0(2131744269), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var71 = new q89(205, uo6.L0(2131748413), "databaseRow", uo6.L0(2131751600), uo6.L0(2131744269), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var72 = new q89(206, uo6.L0(2131747932), uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var72.h = "tg://settings/data/usage";
        q89 q89Var73 = new q89(207, uo6.L0(2131753721), "mediaDownloadSectionRow", uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var74 = new q89(208, uo6.L0(2131742230), uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var75 = new q89(209, uo6.L0(2131742232), uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var76 = new q89(210, uo6.L0(2131742231), uo6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var77 = new q89(211, uo6.L0(2131745672), "resetDownloadRow", uo6.L0(2131751600), 2131232037, new p89(eVar, (byte) 0));
        q89Var77.h = "tg://settings/data/auto-download/reset";
        q89 q89Var78 = new q89(215, uo6.L0(2131743887), "streamSectionRow", uo6.L0(2131751600), 2131232037, new p89(eVar, (byte) 1));
        q89 q89Var79 = new q89(216, uo6.L0(2131751067), "enableStreamRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 7));
        q89 q89Var80 = new q89(217, uo6.L0(2131752539), "callsSectionRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 8));
        q89 q89Var81 = new q89(218, uo6.L0(2131742674), "useLessDataForCallsRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 9));
        q89Var81.h = "tg://settings/data/use-less-data";
        q89 q89Var82 = new q89(219, uo6.L0(2131742703), "quickRepliesRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 10));
        q89 q89Var83 = new q89(220, uo6.L0(2131746165), uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 12));
        q89Var83.h = "tg://settings/data/proxy";
        q89 q89Var84 = new q89(111, uo6.L0(2131746407), "clearDraftsRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 13));
        q89Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        q89 q89Var85 = new q89(222, uo6.L0(2131745491), "saveToGallerySectionRow", uo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 14));
        q89 q89Var86 = new q89(223, uo6.L0(2131745481), "saveToGalleryPeerRow", uo6.L0(2131751600), uo6.L0(2131745491), 2131232037, new ti0(eVar, (byte) 15));
        q89Var86.h = "tg://settings/data/save-to-photos/chats";
        q89 q89Var87 = new q89(224, uo6.L0(2131745488), "saveToGalleryGroupsRow", uo6.L0(2131751600), uo6.L0(2131745491), 2131232037, new ti0(eVar, (byte) 16));
        q89Var87.h = "tg://settings/data/save-to-photos/groups";
        q89 q89Var88 = new q89(225, uo6.L0(2131745490), "saveToGalleryChannelsRow", uo6.L0(2131751600), uo6.L0(2131745491), 2131232037, new ti0(eVar, (byte) 18));
        q89Var88.h = "tg://settings/data/save-to-photos/channels";
        q89 q89Var89 = new q89(300, uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 19));
        q89Var89.h = "tg://settings/appearance/themes";
        q89 q89Var90 = new q89(301, uo6.L0(2131743640), "textSizeHeaderRow", uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 20));
        q89Var90.h = "tg://settings/appearance/text-size";
        q89 q89Var91 = new q89(302, uo6.L0(2131752493), uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 21));
        q89Var91.h = "tg://settings/appearance/wallpapers";
        q89 q89Var92 = new q89(303, uo6.L0(2131745094), null, uo6.L0(2131752134), uo6.L0(2131752168), 2131232039, new ti0(eVar, (byte) 22));
        q89 q89Var93 = new q89(304, uo6.L0(2131745669), "resetRow", uo6.L0(2131752134), uo6.L0(2131752168), 2131232039, new ti0(eVar, (byte) 24));
        q89 q89Var94 = new q89(306, uo6.L0(2131751934), "themeHeaderRow", uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 25));
        q89 q89Var95 = new q89(319, uo6.L0(2131752821), null, uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 26));
        q89 q89Var96 = new q89(320, uo6.L0(2131751635), "createNewThemeRow", uo6.L0(2131752134), uo6.L0(2131752821), 2131232039, new ti0(eVar, (byte) 27));
        q89Var96.h = "tg://settings/appearance/themes/create";
        q89 q89Var97 = new q89(321, uo6.L0(2131752783), "bubbleRadiusHeaderRow", uo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 29));
        q89Var97.h = "tg://settings/appearance/message-corners";
        q89 q89Var98 = new q89(322, uo6.L0(2131752149), "chatListHeaderRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var99 = new q89(323, uo6.L0(2131752146), "swipeGestureHeaderRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var100 = new q89(324, uo6.L0(2131754193), "appIconHeaderRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var100.h = "tg://settings/appearance/app-icon";
        q89 q89Var101 = new q89(305, uo6.L0(2131753738), uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var102 = new q89(328, uo6.L0(2131747818), "nextMediaTapRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var102.h = "tg://settings/appearance/tap-for-next-media";
        q89 q89Var103 = new q89(327, uo6.L0(2131745991), "raiseToListenRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var103.h = "tg://settings/data/raise-to-listen";
        q89 q89Var104 = new q89(310, uo6.L0(2131745989), "raiseToSpeakRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var104.h = "tg://settings/data/raise-to-speak";
        q89 q89Var105 = new q89(326, uo6.L0(2131746997), "pauseOnMediaRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var105.h = "tg://settings/data/pause-music";
        q89 q89Var106 = new q89(325, uo6.L0(2131748073), "bluetoothScoRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var107 = new q89(308, uo6.L0(2131751361), "directShareRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var108 = new q89(311, uo6.L0(2131745188), "sendByEnterRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var109 = new q89(318, uo6.L0(2131751290), "distanceRow", uo6.L0(2131752134), 2131232039, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var110 = new q89(1000, uo6.L0(2131744757), uo6.L0(2131752134), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var111 = new q89(1001, uo6.L0(2131744754), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var112 = new q89(1002, uo6.L0(2131744788), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var113 = new q89(1003, uo6.L0(2131744762), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var114 = new q89(1004, uo6.L0(2131744770), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var115 = new q89(1005, uo6.L0(2131744789), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var116 = new q89(1006, uo6.L0(2131744787), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var117 = new q89(1007, uo6.L0(2131744731), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var118 = new q89(1008, uo6.L0(2131744729), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var119 = new q89(1009, uo6.L0(2131744733), null, uo6.L0(2131752134), uo6.L0(2131744757), 2131232052, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var120 = new q89(600, uo6.L0(2131744310), 2131232053, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var120.h = "tg://settings/appearance/stickers-and-emoji";
        q89 q89Var121 = new q89(601, uo6.L0(2131743851), "suggestRow", uo6.L0(2131744310), 2131232053, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var122 = new q89(602, uo6.L0(2131750756), "featuredStickersHeaderRow", uo6.L0(2131744310), 2131232053, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89 q89Var123 = new q89(603, uo6.L0(2131748318), null, uo6.L0(2131744310), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var124 = new q89(604, uo6.L0(2131754081), null, uo6.L0(2131744310), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        q89 q89Var125 = new q89(605, uo6.L0(2131754086), null, uo6.L0(2131744310), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var126 = new q89(606, uo6.L0(2131748673), "largeEmojiRow", uo6.L0(2131744310), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        q89 q89Var127 = new q89(607, uo6.L0(2131748361), null, uo6.L0(2131746632), uo6.L0(2131748489), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89 q89Var128 = new q89(608, uo6.L0(2131751119), null, uo6.L0(2131744310), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        q89 q89Var129 = new q89(609, uo6.L0(2131743865), "suggestAnimatedEmojiRow", uo6.L0(2131744310), uo6.L0(2131751119), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        q89 q89Var130 = new q89(610, uo6.L0(2131750758), "featuredStickersHeaderRow", uo6.L0(2131744310), uo6.L0(2131751119), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new ba1());
                        return;
                    case 20:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 23:
                        eVar2.presentFragment(new ba1());
                        return;
                    case 24:
                        eVar2.presentFragment(new de3());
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
                        if (yuc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new bv6(i3));
                }
            }
        });
        q89 q89Var131 = new q89(611, uo6.L0(2131751273), null, uo6.L0(2131744310), 2131232053, new p89(eVar, (byte) 2));
        q89Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        q89 q89Var132 = new q89(700, uo6.L0(2131750614), null, 2131232041, new ti0(eVar, (byte) 17));
        q89Var132.h = "tg://settings/folders";
        q89 q89Var133 = new q89(701, uo6.L0(2131751639), "createFilterRow", uo6.L0(2131750614), 2131232041, new Runnable() {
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
                        bxb.s(0, eVar2);
                        return;
                    case 3:
                        bxb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 15:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 16:
                        eVar2.presentFragment(new h7b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        h7b h7bVar = new h7b();
                        h7bVar.w = (byte) 6;
                        h7bVar.o0();
                        eVar2.presentFragment(h7bVar);
                        return;
                    case 19:
                        h7b h7bVar2 = new h7b();
                        h7bVar2.w = (byte) 2;
                        h7bVar2.o0();
                        eVar2.presentFragment(h7bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        h7b h7bVar3 = new h7b();
                        h7bVar3.w = (byte) 1;
                        h7bVar3.o0();
                        eVar2.presentFragment(h7bVar3);
                        return;
                    case 22:
                        h7b h7bVar4 = new h7b();
                        h7bVar4.w = (byte) 4;
                        h7bVar4.o0();
                        eVar2.presentFragment(h7bVar4);
                        return;
                    case 23:
                        h7b h7bVar5 = new h7b();
                        h7bVar5.w = (byte) 3;
                        h7bVar5.o0();
                        eVar2.presentFragment(h7bVar5);
                        return;
                    case 24:
                        h7b h7bVar6 = new h7b();
                        h7bVar6.w = (byte) 10;
                        h7bVar6.o0();
                        eVar2.presentFragment(h7bVar6);
                        return;
                    case 25:
                        h7b h7bVar7 = new h7b();
                        h7bVar7.w = (byte) 11;
                        h7bVar7.o0();
                        eVar2.presentFragment(h7bVar7);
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
        q89Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            q89Var5 = q89Var133;
            q89Var6 = q89Var124;
            q89Var7 = q89Var126;
            q89Var8 = q89Var128;
            q89Var9 = new q89(800, uo6.L0(2131743680), 2131232377, new Runnable() {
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
                            bxb.s(0, eVar2);
                            return;
                        case 3:
                            bxb.s(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new h7b());
                            return;
                        case 15:
                            eVar2.presentFragment(new h7b());
                            return;
                        case 16:
                            eVar2.presentFragment(new h7b());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            h7b h7bVar = new h7b();
                            h7bVar.w = (byte) 6;
                            h7bVar.o0();
                            eVar2.presentFragment(h7bVar);
                            return;
                        case 19:
                            h7b h7bVar2 = new h7b();
                            h7bVar2.w = (byte) 2;
                            h7bVar2.o0();
                            eVar2.presentFragment(h7bVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            h7b h7bVar3 = new h7b();
                            h7bVar3.w = (byte) 1;
                            h7bVar3.o0();
                            eVar2.presentFragment(h7bVar3);
                            return;
                        case 22:
                            h7b h7bVar4 = new h7b();
                            h7bVar4.w = (byte) 4;
                            h7bVar4.o0();
                            eVar2.presentFragment(h7bVar4);
                            return;
                        case 23:
                            h7b h7bVar5 = new h7b();
                            h7bVar5.w = (byte) 3;
                            h7bVar5.o0();
                            eVar2.presentFragment(h7bVar5);
                            return;
                        case 24:
                            h7b h7bVar6 = new h7b();
                            h7bVar6.w = (byte) 10;
                            h7bVar6.o0();
                            eVar2.presentFragment(h7bVar6);
                            return;
                        case 25:
                            h7b h7bVar7 = new h7b();
                            h7bVar7.w = (byte) 11;
                            h7bVar7.o0();
                            eVar2.presentFragment(h7bVar7);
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
            q89Var5 = q89Var133;
            q89Var6 = q89Var124;
            q89Var7 = q89Var126;
            q89Var8 = q89Var128;
            q89Var9 = null;
        }
        if (F(currentAccount, 0)) {
            q89Var10 = new q89(801, uo6.L0(2131746564), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            q89Var11 = new q89(802, uo6.L0(2131746573), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            q89Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            q89Var12 = new q89(803, uo6.L0(2131746530), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            q89Var12 = null;
        }
        if (F(currentAccount, i2)) {
            q89Var13 = new q89(804, uo6.L0(2131746578), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var13 = null;
        }
        if (F(currentAccount, 8)) {
            q89Var14 = new q89(805, uo6.L0(2131746528), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var14 = null;
        }
        if (F(currentAccount, 3)) {
            q89Var15 = new q89(806, uo6.L0(2131746558), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var15 = null;
        }
        if (F(currentAccount, 4)) {
            q89Var16 = new q89(807, uo6.L0(2131746549), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var16 = null;
        }
        if (F(currentAccount, 5)) {
            q89Var17 = new q89(808, uo6.L0(2131746542), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var17 = null;
        }
        if (F(currentAccount, 9)) {
            q89Var18 = new q89(809, uo6.L0(2131746591), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var18 = null;
        }
        if (F(currentAccount, 6)) {
            q89Var19 = new q89(810, uo6.L0(2131746553), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var19 = null;
        }
        if (F(currentAccount, 7)) {
            q89Var20 = new q89(811, uo6.L0(2131746588), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var20 = null;
        }
        if (F(currentAccount, 10)) {
            q89Var21 = new q89(812, uo6.L0(2131746586), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var21 = null;
        }
        if (F(currentAccount, 12)) {
            q89Var22 = new q89(813, uo6.L0(2131746570), uo6.L0(2131743680), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            a19 a19Var = new a19(eVar2, 0, false);
                            a19Var.B0();
                            eVar2.showDialog(a19Var);
                            return;
                        case 1:
                            a19 a19Var2 = new a19(eVar2, 11, false);
                            a19Var2.B0();
                            eVar2.showDialog(a19Var2);
                            return;
                        case 2:
                            a19 a19Var3 = new a19(eVar2, 1, false);
                            a19Var3.B0();
                            eVar2.showDialog(a19Var3);
                            return;
                        case 3:
                            a19 a19Var4 = new a19(eVar2, 2, false);
                            a19Var4.B0();
                            eVar2.showDialog(a19Var4);
                            return;
                        case 4:
                            a19 a19Var5 = new a19(eVar2, 8, false);
                            a19Var5.B0();
                            eVar2.showDialog(a19Var5);
                            return;
                        case 5:
                            a19 a19Var6 = new a19(eVar2, 3, false);
                            a19Var6.B0();
                            eVar2.showDialog(a19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            a19 a19Var7 = new a19(eVar2, 4, false);
                            a19Var7.B0();
                            eVar2.showDialog(a19Var7);
                            return;
                        case 8:
                            a19 a19Var8 = new a19(eVar2, 5, false);
                            a19Var8.B0();
                            eVar2.showDialog(a19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            a19 a19Var9 = new a19(eVar2, 9, false);
                            a19Var9.B0();
                            eVar2.showDialog(a19Var9);
                            return;
                        case 11:
                            a19 a19Var10 = new a19(eVar2, 6, false);
                            a19Var10.B0();
                            eVar2.showDialog(a19Var10);
                            return;
                        case 12:
                            a19 a19Var11 = new a19(eVar2, 7, false);
                            a19Var11.B0();
                            eVar2.showDialog(a19Var11);
                            return;
                        case 13:
                            a19 a19Var12 = new a19(eVar2, 10, false);
                            a19Var12.B0();
                            eVar2.showDialog(a19Var12);
                            return;
                        case 14:
                            a19 a19Var13 = new a19(eVar2, 12, false);
                            a19Var13.B0();
                            eVar2.showDialog(a19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ul6());
                            return;
                        case 16:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(3);
                            ul6Var2.h0(1);
                            return;
                        case 19:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.i0(3);
                            ul6Var3.h0(2);
                            return;
                        case 20:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.i0(28700);
                            ul6Var5.h0(16388);
                            return;
                        case 23:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            ul6Var6.i0(28700);
                            ul6Var6.h0(8200);
                            return;
                        case 24:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(28700);
                            ul6Var7.h0(4112);
                            return;
                        case 25:
                            ul6 ul6Var8 = new ul6();
                            eVar2.presentFragment(ul6Var8);
                            ul6Var8.h0(360928);
                            return;
                        case 26:
                            ul6 ul6Var9 = new ul6();
                            eVar2.presentFragment(ul6Var9);
                            ul6Var9.i0(360928);
                            ul6Var9.h0(32);
                            return;
                        case 27:
                            ul6 ul6Var10 = new ul6();
                            eVar2.presentFragment(ul6Var10);
                            ul6Var10.i0(360928);
                            ul6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            ul6 ul6Var11 = new ul6();
                            eVar2.presentFragment(ul6Var11);
                            ul6Var11.i0(360928);
                            ul6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            q89Var22 = null;
        }
        q89 q89Var134 = new q89(900, uo6.L0(2131746632), null, 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var134.h = "tg://settings/power-saving";
        q89 q89Var135 = new q89(901, uo6.L0(2131748489), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var135.h = "tg://settings/power-saving/stickers";
        q89 q89Var136 = new q89(902, uo6.L0(2131748501), null, uo6.L0(2131746632), uo6.L0(2131748489), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var137 = new q89(903, uo6.L0(2131748503), null, uo6.L0(2131746632), uo6.L0(2131748489), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var138 = new q89(904, uo6.L0(2131748494), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var138.h = "tg://settings/power-saving/emoji";
        q89 q89Var139 = new q89(905, uo6.L0(2131748501), null, uo6.L0(2131746632), uo6.L0(2131748494), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var140 = new q89(906, uo6.L0(2131748500), null, uo6.L0(2131746632), uo6.L0(2131748494), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var141 = new q89(907, uo6.L0(2131748503), null, uo6.L0(2131746632), uo6.L0(2131748494), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var142 = new q89(908, uo6.L0(2131748495), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var142.h = "tg://settings/power-saving/effects";
        q89 q89Var143 = new q89(909, uo6.L0(2131748498), null, uo6.L0(2131746632), uo6.L0(2131748495), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89Var143.h = "tg://settings/power-saving/background";
        q89 q89Var144 = new q89(910, uo6.L0(2131748486), null, uo6.L0(2131746632), uo6.L0(2131748495), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        q89 q89Var145 = new q89(911, uo6.L0(2131748490), null, uo6.L0(2131746632), uo6.L0(2131748495), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        a19 a19Var = new a19(eVar2, 0, false);
                        a19Var.B0();
                        eVar2.showDialog(a19Var);
                        return;
                    case 1:
                        a19 a19Var2 = new a19(eVar2, 11, false);
                        a19Var2.B0();
                        eVar2.showDialog(a19Var2);
                        return;
                    case 2:
                        a19 a19Var3 = new a19(eVar2, 1, false);
                        a19Var3.B0();
                        eVar2.showDialog(a19Var3);
                        return;
                    case 3:
                        a19 a19Var4 = new a19(eVar2, 2, false);
                        a19Var4.B0();
                        eVar2.showDialog(a19Var4);
                        return;
                    case 4:
                        a19 a19Var5 = new a19(eVar2, 8, false);
                        a19Var5.B0();
                        eVar2.showDialog(a19Var5);
                        return;
                    case 5:
                        a19 a19Var6 = new a19(eVar2, 3, false);
                        a19Var6.B0();
                        eVar2.showDialog(a19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        a19 a19Var7 = new a19(eVar2, 4, false);
                        a19Var7.B0();
                        eVar2.showDialog(a19Var7);
                        return;
                    case 8:
                        a19 a19Var8 = new a19(eVar2, 5, false);
                        a19Var8.B0();
                        eVar2.showDialog(a19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        a19 a19Var9 = new a19(eVar2, 9, false);
                        a19Var9.B0();
                        eVar2.showDialog(a19Var9);
                        return;
                    case 11:
                        a19 a19Var10 = new a19(eVar2, 6, false);
                        a19Var10.B0();
                        eVar2.showDialog(a19Var10);
                        return;
                    case 12:
                        a19 a19Var11 = new a19(eVar2, 7, false);
                        a19Var11.B0();
                        eVar2.showDialog(a19Var11);
                        return;
                    case 13:
                        a19 a19Var12 = new a19(eVar2, 10, false);
                        a19Var12.B0();
                        eVar2.showDialog(a19Var12);
                        return;
                    case 14:
                        a19 a19Var13 = new a19(eVar2, 12, false);
                        a19Var13.B0();
                        eVar2.showDialog(a19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ul6());
                        return;
                    case 16:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(3);
                        ul6Var2.h0(1);
                        return;
                    case 19:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.i0(3);
                        ul6Var3.h0(2);
                        return;
                    case 20:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.i0(28700);
                        ul6Var5.h0(16388);
                        return;
                    case 23:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        ul6Var6.i0(28700);
                        ul6Var6.h0(8200);
                        return;
                    case 24:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(28700);
                        ul6Var7.h0(4112);
                        return;
                    case 25:
                        ul6 ul6Var8 = new ul6();
                        eVar2.presentFragment(ul6Var8);
                        ul6Var8.h0(360928);
                        return;
                    case 26:
                        ul6 ul6Var9 = new ul6();
                        eVar2.presentFragment(ul6Var9);
                        ul6Var9.i0(360928);
                        ul6Var9.h0(32);
                        return;
                    case 27:
                        ul6 ul6Var10 = new ul6();
                        eVar2.presentFragment(ul6Var10);
                        ul6Var10.i0(360928);
                        ul6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        ul6 ul6Var11 = new ul6();
                        eVar2.presentFragment(ul6Var11);
                        ul6Var11.i0(360928);
                        ul6Var11.h0(128);
                        return;
                }
            }
        });
        if (xwa.e()) {
            q89Var23 = new q89(326, uo6.L0(2131748497), null, uo6.L0(2131746632), uo6.L0(2131748495), 2131232033, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.i0(360928);
                            ul6Var.h0(256);
                            return;
                        case 1:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(360928);
                            ul6Var2.h0(32768);
                            return;
                        case 2:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(1024);
                            return;
                        case 5:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.h0(2048);
                            return;
                        case 6:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            while (true) {
                                ArrayList arrayList = ul6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ol6) arrayList.get(i3)).f) {
                                        ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                            return;
                        case 13:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                            eVar2.presentFragment(PasscodeActivity.v0());
                            return;
                        case 19:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(3);
                            ul6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            a49 a49Var = new a49();
                            a49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(a49Var);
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
            q89Var23 = null;
        }
        q89 q89Var146 = new q89(912, uo6.L0(2131748491), null, uo6.L0(2131746632), uo6.L0(2131748495), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89 q89Var147 = new q89(913, uo6.L0(2131748496), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var147.h = "tg://settings/power-saving/call-animations";
        q89 q89Var148 = new q89(214, uo6.L0(2131748499), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var148.h = "tg://settings/power-saving/videos";
        q89 q89Var149 = new q89(213, uo6.L0(2131748502), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var149.h = "tg://settings/power-saving/gifs";
        q89 q89Var150 = new q89(914, uo6.L0(2131748485), uo6.L0(2131746632), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var150.h = "tg://settings/power-saving/transitions";
        q89 q89Var151 = new q89(400, uo6.L0(2131748696), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var151.h = "tg://settings/language";
        q89 q89Var152 = new q89(405, uo6.L0(2131744883), uo6.L0(2131748696), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var152.h = "tg://settings/language/show-button";
        if (cq7.w1(currentAccount).o4.s()) {
            q89 q89Var153 = new q89(406, uo6.L0(2131751281), uo6.L0(2131748696), 2131232044, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ul6 ul6Var = new ul6();
                            eVar2.presentFragment(ul6Var);
                            ul6Var.i0(360928);
                            ul6Var.h0(256);
                            return;
                        case 1:
                            ul6 ul6Var2 = new ul6();
                            eVar2.presentFragment(ul6Var2);
                            ul6Var2.i0(360928);
                            ul6Var2.h0(32768);
                            return;
                        case 2:
                            ul6 ul6Var3 = new ul6();
                            eVar2.presentFragment(ul6Var3);
                            ul6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ul6 ul6Var4 = new ul6();
                            eVar2.presentFragment(ul6Var4);
                            ul6Var4.h0(1024);
                            return;
                        case 5:
                            ul6 ul6Var5 = new ul6();
                            eVar2.presentFragment(ul6Var5);
                            ul6Var5.h0(2048);
                            return;
                        case 6:
                            ul6 ul6Var6 = new ul6();
                            eVar2.presentFragment(ul6Var6);
                            while (true) {
                                ArrayList arrayList = ul6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ol6) arrayList.get(i3)).f) {
                                        ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                            return;
                        case 13:
                            k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                            eVar2.presentFragment(PasscodeActivity.v0());
                            return;
                        case 19:
                            ul6 ul6Var7 = new ul6();
                            eVar2.presentFragment(ul6Var7);
                            ul6Var7.i0(3);
                            ul6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            a49 a49Var = new a49();
                            a49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(a49Var);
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
            q89Var153.h = "tg://settings/language/do-not-translate";
            q89Var44 = q89Var153;
        }
        q89 q89Var154 = new q89(402, uo6.L0(2131753939), uo6.L0(2131745035), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var154.h = "tg://settings/ask-question";
        q89 q89Var155 = new q89(403, uo6.L0(2131743691), uo6.L0(2131745035), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var155.h = "tg://settings/faq";
        q89 q89Var156 = new q89(404, uo6.L0(2131746349), uo6.L0(2131745035), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ul6 ul6Var = new ul6();
                        eVar2.presentFragment(ul6Var);
                        ul6Var.i0(360928);
                        ul6Var.h0(256);
                        return;
                    case 1:
                        ul6 ul6Var2 = new ul6();
                        eVar2.presentFragment(ul6Var2);
                        ul6Var2.i0(360928);
                        ul6Var2.h0(32768);
                        return;
                    case 2:
                        ul6 ul6Var3 = new ul6();
                        eVar2.presentFragment(ul6Var3);
                        ul6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ul6 ul6Var4 = new ul6();
                        eVar2.presentFragment(ul6Var4);
                        ul6Var4.h0(1024);
                        return;
                    case 5:
                        ul6 ul6Var5 = new ul6();
                        eVar2.presentFragment(ul6Var5);
                        ul6Var5.h0(2048);
                        return;
                    case 6:
                        ul6 ul6Var6 = new ul6();
                        eVar2.presentFragment(ul6Var6);
                        while (true) {
                            ArrayList arrayList = ul6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ol6) arrayList.get(i3)).f) {
                                    ul6Var6.b.k1(new ri(ul6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131743689, null));
                        return;
                    case 13:
                        k31.u(eVar2.getParentActivity(), uo6.M0(2131746347, null));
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
                        eVar2.presentFragment(PasscodeActivity.v0());
                        return;
                    case 19:
                        ul6 ul6Var7 = new ul6();
                        eVar2.presentFragment(ul6Var7);
                        ul6Var7.i0(3);
                        ul6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        a49 a49Var = new a49();
                        a49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(a49Var);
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
        q89Var156.h = "tg://settings/privacy-policy";
        return new q89[]{q89Var24, q89Var25, q89Var26, q89Var27, q89Var28, q89Var29, q89Var30, q89Var31, q89Var32, q89Var33, q89Var34, q89Var35, q89Var36, q89Var37, q89Var38, q89Var39, q89Var40, q89Var, q89Var42, q89Var43, q89Var2, q89Var45, q89Var46, q89Var47, q89Var48, q89Var49, q89Var50, q89Var51, q89Var52, q89Var53, q89Var3, q89Var4, q89Var55, q89Var56, q89Var57, q89Var58, q89Var59, q89Var60, q89Var61, q89Var62, q89Var63, q89Var64, q89Var65, q89Var66, q89Var67, q89Var68, q89Var69, q89Var70, q89Var71, q89Var72, q89Var73, q89Var74, q89Var75, q89Var76, q89Var77, q89Var78, q89Var79, q89Var80, q89Var81, q89Var82, q89Var83, q89Var84, q89Var85, q89Var86, q89Var87, q89Var88, q89Var89, q89Var90, q89Var91, q89Var92, q89Var93, q89Var94, q89Var95, q89Var96, q89Var97, q89Var98, q89Var99, q89Var100, q89Var101, q89Var102, q89Var103, q89Var104, q89Var105, q89Var106, q89Var107, q89Var108, q89Var109, q89Var110, q89Var111, q89Var112, q89Var113, q89Var114, q89Var115, q89Var116, q89Var117, q89Var118, q89Var119, q89Var120, q89Var121, q89Var122, q89Var123, q89Var6, q89Var125, q89Var7, q89Var127, q89Var8, q89Var129, q89Var130, q89Var131, q89Var132, q89Var5, q89Var9, q89Var10, q89Var11, q89Var12, q89Var13, q89Var14, q89Var15, q89Var16, q89Var17, q89Var18, q89Var19, q89Var20, q89Var21, q89Var22, q89Var134, q89Var135, q89Var136, q89Var137, q89Var138, q89Var139, q89Var140, q89Var141, q89Var142, q89Var143, q89Var144, q89Var145, q89Var23, q89Var146, q89Var147, q89Var148, q89Var149, q89Var150, q89Var151, q89Var152, q89Var44, q89Var154, q89Var155, q89Var156};
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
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
            pl4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof q89) {
                ((q89) obj2).g = i;
            } else if (obj2 instanceof pp7) {
                ((pp7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        cq7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = cq7.w1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(cq7.w1(i).n2);
        }
        if (this.I == null && !this.J) {
            this.J = true;
            TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
            tLMethod_messages_getWebPage.url = uo6.M0(2131743689, null);
            tLMethod_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWebPage, new qk5(this, (byte) 21));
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
                    ((ProfileActivity) eVar).S.b.getImageReceiver().v0(false);
                    ((ProfileActivity) this.e).S.d.setText(uo6.M0(2131745033, null));
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            f();
            return;
        }
        nv3 nv3Var = Utilities.g;
        x39 x39Var = new x39(this, str, (byte) 18);
        this.y = x39Var;
        nv3Var.c(x39Var, 300L);
    }

    public final void K() {
        String[] strArr;
        q89 q89Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            q89[] q89VarArr = this.c;
            if (i >= q89VarArr.length) {
                break;
            }
            q89 q89Var2 = q89VarArr[i];
            if (q89Var2 != null) {
                hashMap.put(Integer.valueOf(q89Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = cq7.g1().getStringSet("settingsSearchRecent2", null);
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
                        pp7 pp7Var = new pp7(readString, strArr, serializedData.readString(false));
                        pp7Var.d = readInt32;
                        arrayList.add(pp7Var);
                    } else if (readInt322 == 1 && (q89Var = (q89) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, q89Var.f)) {
                        q89Var.g = readInt32;
                        arrayList.add(q89Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new iv7(this, (byte) 12));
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        q89 q89Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((tr5) view).setText(uo6.M0(2131745025, null));
                    return;
                }
                return;
            }
            ((rh5) view).setText(uo6.M0(2131745038, null));
            return;
        }
        cua cuaVar = (cua) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                q89 q89Var2 = (q89) arrayList.get(i);
                if (i > 0) {
                    q89Var = (q89) this.r.get(i - 1);
                }
                if (q89Var != null && q89Var.e == q89Var2.e) {
                    i2 = 0;
                } else {
                    i2 = q89Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = q89Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                cuaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int l = yw2.l(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + l);
            String[] strArr2 = ((pp7) this.s.get(l)).b;
            if (l < this.r.size() - 1) {
                z2 = true;
            }
            cuaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof q89) {
                q89 q89Var3 = (q89) obj;
                String str = q89Var3.a;
                String[] strArr3 = q89Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                cuaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof pp7) {
                pp7 pp7Var = (pp7) obj;
                String str2 = pp7Var.a;
                String[] strArr4 = pp7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                cuaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int l2 = yw2.l(1, i, arrayList2);
        pp7 pp7Var2 = (pp7) this.d.get(l2);
        String str3 = pp7Var2.a;
        String[] strArr5 = pp7Var2.b;
        if (l2 < arrayList2.size() - 1) {
            z2 = true;
        }
        cuaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View cuaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                cuaVar = new tr5(context, 16);
            } else {
                cuaVar = new rh5(context, null);
            }
        } else {
            cuaVar = new cua(context);
        }
        cuaVar.setLayoutParams(new ho9(-1, -2));
        return new vo9(cuaVar);
    }
}
