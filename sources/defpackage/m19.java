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
public class m19 extends fg9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public l19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public zz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public m19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (oj7.s1(i).N3() && !ilc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && oj7.s1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.K(i)) {
                if (i2 == 1006 && !DictationAsr.m()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static l19[] I(final e eVar) {
        l19 l19Var;
        l19 l19Var2;
        l19 l19Var3;
        l19 l19Var4;
        l19 l19Var5;
        l19 l19Var6;
        l19 l19Var7;
        l19 l19Var8;
        l19 l19Var9;
        l19 l19Var10;
        int i;
        l19 l19Var11;
        int i2;
        l19 l19Var12;
        l19 l19Var13;
        l19 l19Var14;
        l19 l19Var15;
        l19 l19Var16;
        l19 l19Var17;
        l19 l19Var18;
        l19 l19Var19;
        l19 l19Var20;
        l19 l19Var21;
        l19 l19Var22;
        l19 l19Var23;
        final int currentAccount = eVar.getCurrentAccount();
        l19 l19Var24 = new l19(500, ki6.L0(2131751223), 0, new zz8(eVar, eVar.getResourceProvider(), (byte) 2));
        l19 l19Var25 = new l19(501, ki6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var25.h = "tg://settings/edit/change-number";
        l19 l19Var26 = new l19(502, ki6.L0(2131754461), 0, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var26.h = "tg://settings/edit/add-account";
        l19 l19Var27 = new l19(1, ki6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var27.h = "tg://settings/notifications";
        l19 l19Var28 = new l19(2, ki6.L0(2131747520), ki6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var28.h = "tg://settings/notifications/private-chats";
        l19 l19Var29 = new l19(3, ki6.L0(2131747549), ki6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 11));
        l19Var29.h = "tg://settings/notifications/groups";
        l19 l19Var30 = new l19(4, ki6.L0(2131747563), ki6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 23));
        l19Var30.h = "tg://settings/notifications/channels";
        l19 l19Var31 = new l19(5, ki6.L0(2131742833), "callsSectionRow", ki6.L0(2131747564), 2131232272, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var32 = new l19(6, ki6.L0(2131753719), "badgeNumberSection", ki6.L0(2131747564), 2131232272, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var33 = new l19(7, ki6.L0(2131748940), "inappSectionRow", ki6.L0(2131747564), 2131232272, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var34 = new l19(8, ki6.L0(2131751749), "contactJoinedRow", ki6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 28));
        l19Var34.h = "tg://settings/notifications/new-contacts";
        l19 l19Var35 = new l19(9, ki6.L0(2131746870), "pinnedMessageRow", ki6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var35.h = "tg://settings/notifications/pinned-messages";
        l19 l19Var36 = new l19(10, ki6.L0(2131745751), "resetNotificationsRow", ki6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var36.h = "tg://settings/notifications/reset";
        l19 l19Var37 = new l19(11, ki6.L0(2131747518), "notificationsServiceRow", ki6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19 l19Var38 = new l19(12, ki6.L0(2131747517), "notificationsServiceConnectionRow", ki6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19 l19Var39 = new l19(13, ki6.L0(2131745915), "repeatRow", ki6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19 l19Var40 = new l19(100, ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var40.h = "tg://settings/privacy";
        l19 l19Var41 = new l19(109, ki6.L0(2131743496), ki6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var41.h = "tg://settings/privacy/2sv";
        l19 l19Var42 = new l19(124, ki6.L0(2131753836), ki6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ilc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!ilc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = ki6.M0(2131746399, null);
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
        l19Var42.h = "tg://settings/privacy/auto-delete";
        l19 l19Var43 = new l19(108, ki6.L0(2131747299), ki6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var43.h = "tg://settings/privacy/passcode";
        l19 l19Var44 = null;
        if (joa.i1) {
            l19Var = l19Var41;
            l19Var2 = new l19(125, ki6.L0(2131751161), "emailLoginRow", ki6.L0(2131746415), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.c0(360928);
                            jf6Var.b0(256);
                            return;
                        case 1:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(360928);
                            jf6Var2.b0(32768);
                            return;
                        case 2:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(1024);
                            return;
                        case 5:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.b0(2048);
                            return;
                        case 6:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            while (true) {
                                ArrayList arrayList = jf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((df6) arrayList.get(i3)).f) {
                                        jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(3);
                            jf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            tw8 tw8Var = new tw8();
                            tw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(tw8Var);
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
            l19Var2.h = "tg://settings/privacy/login-email";
        } else {
            l19Var = l19Var41;
            l19Var2 = null;
        }
        l19 l19Var45 = new l19(101, ki6.L0(2131753667), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var45.h = "tg://settings/privacy/blocked";
        l19 l19Var46 = new l19(110, ki6.L0(2131745185), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var46.h = "tg://settings/devices";
        l19 l19Var47 = new l19(105, ki6.L0(2131746434), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var47.h = "tg://settings/privacy/phone-number/";
        l19 l19Var48 = new l19(102, ki6.L0(2131746459), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var48.h = "tg://settings/privacy/last-seen";
        l19 l19Var49 = new l19(103, ki6.L0(2131746421), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var49.h = "tg://settings/privacy/profile-photos";
        l19 l19Var50 = new l19(104, ki6.L0(2131746481), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var50.h = "tg://settings/privacy/forwards";
        l19 l19Var51 = new l19(122, ki6.L0(2131746444), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var51.h = "tg://settings/privacy/calls/p2p";
        l19 l19Var52 = new l19(106, ki6.L0(2131752571), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var52.h = "tg://settings/privacy/calls";
        l19 l19Var53 = new l19(107, ki6.L0(2131746461), ki6.L0(2131746415), 2131232365, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var53.h = "tg://settings/privacy/invites";
        l19 l19Var54 = new l19(123, ki6.L0(2131746402), ki6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ilc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!ilc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = ki6.M0(2131746399, null);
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
        l19Var54.h = "tg://settings/privacy/voice";
        if (oj7.s1(currentAccount).n4.U0.f()) {
            l19Var3 = l19Var54;
            l19Var4 = new l19(121, ki6.L0(2131754156), "newChatsRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                            if (ilc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new no6(i3));
                    }
                }
            });
            l19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            l19Var3 = l19Var54;
            l19Var4 = null;
        }
        l19 l19Var55 = new l19(112, ki6.L0(2131751555), "deleteAccountRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var55.h = "tg://settings/privacy/self-destruct";
        l19 l19Var56 = new l19(113, ki6.L0(2131746441), "paymentsClearRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        l19 l19Var57 = new l19(114, ki6.L0(2131742368), ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var57.h = "tg://settings/privacy/active-websites";
        l19 l19Var58 = new l19(115, ki6.L0(2131743852), "contactsDeleteRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        l19 l19Var59 = new l19(116, ki6.L0(2131743854), "contactsSyncRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        l19 l19Var60 = new l19(117, ki6.L0(2131743968), "contactsSuggestRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        l19 l19Var61 = new l19(118, ki6.L0(2131748407), "secretMapRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var61.h = "tg://settings/privacy/data-settings/map-provider";
        l19 l19Var62 = new l19(119, ki6.L0(2131745324), "secretWebpageRow", ki6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var62.h = "tg://settings/privacy/data-settings/link-previews";
        l19 l19Var63 = new l19(120, ki6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var63.h = "tg://settings/devices";
        l19 l19Var64 = new l19(121, ki6.L0(2131743764), "terminateAllSessionsRow", ki6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var64.h = "tg://settings/devices/terminate-sessions";
        l19 l19Var65 = new l19(122, ki6.L0(2131748635), ki6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var65.h = "tg://settings/devices/link-desktop";
        l19 l19Var66 = new l19(200, ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var66.h = "tg://settings/privacy/data-settings";
        l19 l19Var67 = new l19(201, ki6.L0(2131751635), "usageSectionRow", ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var68 = new l19(202, ki6.L0(2131744376), ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var68.h = "tg://settings/data/storage";
        l19 l19Var69 = new l19(203, ki6.L0(2131748781), "keepMediaRow", ki6.L0(2131751636), ki6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var70 = new l19(204, ki6.L0(2131752034), "cacheRow", ki6.L0(2131751636), ki6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var71 = new l19(205, ki6.L0(2131748492), "databaseRow", ki6.L0(2131751636), ki6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var72 = new l19(206, ki6.L0(2131748009), ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var72.h = "tg://settings/data/usage";
        l19 l19Var73 = new l19(207, ki6.L0(2131753753), "mediaDownloadSectionRow", ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var74 = new l19(208, ki6.L0(2131742341), ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var75 = new l19(209, ki6.L0(2131742343), ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var76 = new l19(210, ki6.L0(2131742342), ki6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var77 = new l19(211, ki6.L0(2131745750), "resetDownloadRow", ki6.L0(2131751636), 2131232032, new k19(eVar, (byte) 0));
        l19Var77.h = "tg://settings/data/auto-download/reset";
        l19 l19Var78 = new l19(215, ki6.L0(2131743994), "streamSectionRow", ki6.L0(2131751636), 2131232032, new k19(eVar, (byte) 1));
        l19 l19Var79 = new l19(216, ki6.L0(2131751103), "enableStreamRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 7));
        l19 l19Var80 = new l19(217, ki6.L0(2131752571), "callsSectionRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 8));
        l19 l19Var81 = new l19(218, ki6.L0(2131742783), "useLessDataForCallsRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 9));
        l19Var81.h = "tg://settings/data/use-less-data";
        l19 l19Var82 = new l19(219, ki6.L0(2131742812), "quickRepliesRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 10));
        l19 l19Var83 = new l19(220, ki6.L0(2131746243), ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 12));
        l19Var83.h = "tg://settings/data/proxy";
        l19 l19Var84 = new l19(111, ki6.L0(2131746485), "clearDraftsRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 13));
        l19Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        l19 l19Var85 = new l19(222, ki6.L0(2131745569), "saveToGallerySectionRow", ki6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 14));
        l19 l19Var86 = new l19(223, ki6.L0(2131745559), "saveToGalleryPeerRow", ki6.L0(2131751636), ki6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 15));
        l19Var86.h = "tg://settings/data/save-to-photos/chats";
        l19 l19Var87 = new l19(224, ki6.L0(2131745566), "saveToGalleryGroupsRow", ki6.L0(2131751636), ki6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 16));
        l19Var87.h = "tg://settings/data/save-to-photos/groups";
        l19 l19Var88 = new l19(225, ki6.L0(2131745568), "saveToGalleryChannelsRow", ki6.L0(2131751636), ki6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 18));
        l19Var88.h = "tg://settings/data/save-to-photos/channels";
        l19 l19Var89 = new l19(300, ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 19));
        l19Var89.h = "tg://settings/appearance/themes";
        l19 l19Var90 = new l19(301, ki6.L0(2131743747), "textSizeHeaderRow", ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 20));
        l19Var90.h = "tg://settings/appearance/text-size";
        l19 l19Var91 = new l19(302, ki6.L0(2131752525), ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 21));
        l19Var91.h = "tg://settings/appearance/wallpapers";
        l19 l19Var92 = new l19(303, ki6.L0(2131745172), null, ki6.L0(2131752169), ki6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 22));
        l19 l19Var93 = new l19(304, ki6.L0(2131745747), "resetRow", ki6.L0(2131752169), ki6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 24));
        l19 l19Var94 = new l19(306, ki6.L0(2131751970), "themeHeaderRow", ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 25));
        l19 l19Var95 = new l19(319, ki6.L0(2131752853), null, ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 26));
        l19 l19Var96 = new l19(320, ki6.L0(2131751671), "createNewThemeRow", ki6.L0(2131752169), ki6.L0(2131752853), 2131232034, new hh0(eVar, (byte) 27));
        l19Var96.h = "tg://settings/appearance/themes/create";
        l19 l19Var97 = new l19(321, ki6.L0(2131752815), "bubbleRadiusHeaderRow", ki6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 29));
        l19Var97.h = "tg://settings/appearance/message-corners";
        l19 l19Var98 = new l19(322, ki6.L0(2131752184), "chatListHeaderRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var99 = new l19(323, ki6.L0(2131752181), "swipeGestureHeaderRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var100 = new l19(324, ki6.L0(2131754225), "appIconHeaderRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var100.h = "tg://settings/appearance/app-icon";
        l19 l19Var101 = new l19(305, ki6.L0(2131753770), ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var102 = new l19(328, ki6.L0(2131747895), "nextMediaTapRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var102.h = "tg://settings/appearance/tap-for-next-media";
        l19 l19Var103 = new l19(327, ki6.L0(2131746069), "raiseToListenRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var103.h = "tg://settings/data/raise-to-listen";
        l19 l19Var104 = new l19(310, ki6.L0(2131746067), "raiseToSpeakRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var104.h = "tg://settings/data/raise-to-speak";
        l19 l19Var105 = new l19(326, ki6.L0(2131747074), "pauseOnMediaRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var105.h = "tg://settings/data/pause-music";
        l19 l19Var106 = new l19(325, ki6.L0(2131748150), "bluetoothScoRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var107 = new l19(308, ki6.L0(2131751397), "directShareRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var108 = new l19(311, ki6.L0(2131745266), "sendByEnterRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var109 = new l19(318, ki6.L0(2131751326), "distanceRow", ki6.L0(2131752169), 2131232034, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var110 = new l19(1000, ki6.L0(2131744864), ki6.L0(2131752169), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var111 = new l19(1001, ki6.L0(2131744861), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var112 = new l19(1002, ki6.L0(2131744895), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var113 = new l19(1003, ki6.L0(2131744869), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var114 = new l19(1004, ki6.L0(2131744877), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var115 = new l19(1005, ki6.L0(2131744896), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var116 = new l19(1006, ki6.L0(2131744894), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var117 = new l19(1007, ki6.L0(2131744838), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var118 = new l19(1008, ki6.L0(2131744836), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var119 = new l19(1009, ki6.L0(2131744840), null, ki6.L0(2131752169), ki6.L0(2131744864), 2131232047, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var120 = new l19(600, ki6.L0(2131744417), 2131232048, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var120.h = "tg://settings/appearance/stickers-and-emoji";
        l19 l19Var121 = new l19(601, ki6.L0(2131743958), "suggestRow", ki6.L0(2131744417), 2131232048, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var122 = new l19(602, ki6.L0(2131750792), "featuredStickersHeaderRow", ki6.L0(2131744417), 2131232048, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19 l19Var123 = new l19(603, ki6.L0(2131748397), null, ki6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var124 = new l19(604, ki6.L0(2131754113), null, ki6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        l19 l19Var125 = new l19(605, ki6.L0(2131754118), null, ki6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var126 = new l19(606, ki6.L0(2131748752), "largeEmojiRow", ki6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        l19 l19Var127 = new l19(607, ki6.L0(2131748440), null, ki6.L0(2131746710), ki6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19 l19Var128 = new l19(608, ki6.L0(2131751155), null, ki6.L0(2131744417), 2131231519, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        l19 l19Var129 = new l19(609, ki6.L0(2131743972), "suggestAnimatedEmojiRow", ki6.L0(2131744417), ki6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        l19 l19Var130 = new l19(610, ki6.L0(2131750794), "featuredStickersHeaderRow", ki6.L0(2131744417), ki6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (ilc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new no6(i3));
                }
            }
        });
        l19 l19Var131 = new l19(611, ki6.L0(2131751309), null, ki6.L0(2131744417), 2131232048, new k19(eVar, (byte) 2));
        l19Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        l19 l19Var132 = new l19(700, ki6.L0(2131750650), null, 2131232036, new hh0(eVar, (byte) 17));
        l19Var132.h = "tg://settings/folders";
        l19 l19Var133 = new l19(701, ki6.L0(2131751675), "createFilterRow", ki6.L0(2131750650), 2131232036, new Runnable() {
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
                        ss9.n(0, eVar2);
                        return;
                    case 3:
                        ss9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new oya());
                        return;
                    case 15:
                        eVar2.presentFragment(new oya());
                        return;
                    case 16:
                        eVar2.presentFragment(new oya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        oya oyaVar = new oya();
                        oyaVar.w = (byte) 6;
                        oyaVar.i0();
                        eVar2.presentFragment(oyaVar);
                        return;
                    case 19:
                        oya oyaVar2 = new oya();
                        oyaVar2.w = (byte) 2;
                        oyaVar2.i0();
                        eVar2.presentFragment(oyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        oya oyaVar3 = new oya();
                        oyaVar3.w = (byte) 1;
                        oyaVar3.i0();
                        eVar2.presentFragment(oyaVar3);
                        return;
                    case 22:
                        oya oyaVar4 = new oya();
                        oyaVar4.w = (byte) 4;
                        oyaVar4.i0();
                        eVar2.presentFragment(oyaVar4);
                        return;
                    case 23:
                        oya oyaVar5 = new oya();
                        oyaVar5.w = (byte) 3;
                        oyaVar5.i0();
                        eVar2.presentFragment(oyaVar5);
                        return;
                    case 24:
                        oya oyaVar6 = new oya();
                        oyaVar6.w = (byte) 10;
                        oyaVar6.i0();
                        eVar2.presentFragment(oyaVar6);
                        return;
                    case 25:
                        oya oyaVar7 = new oya();
                        oyaVar7.w = (byte) 11;
                        oyaVar7.i0();
                        eVar2.presentFragment(oyaVar7);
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
        l19Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            l19Var5 = l19Var133;
            l19Var6 = l19Var124;
            l19Var7 = l19Var126;
            l19Var8 = l19Var128;
            l19Var9 = new l19(800, ki6.L0(2131743787), 2131232372, new Runnable() {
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
                            ss9.n(0, eVar2);
                            return;
                        case 3:
                            ss9.n(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new oya());
                            return;
                        case 15:
                            eVar2.presentFragment(new oya());
                            return;
                        case 16:
                            eVar2.presentFragment(new oya());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            oya oyaVar = new oya();
                            oyaVar.w = (byte) 6;
                            oyaVar.i0();
                            eVar2.presentFragment(oyaVar);
                            return;
                        case 19:
                            oya oyaVar2 = new oya();
                            oyaVar2.w = (byte) 2;
                            oyaVar2.i0();
                            eVar2.presentFragment(oyaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            oya oyaVar3 = new oya();
                            oyaVar3.w = (byte) 1;
                            oyaVar3.i0();
                            eVar2.presentFragment(oyaVar3);
                            return;
                        case 22:
                            oya oyaVar4 = new oya();
                            oyaVar4.w = (byte) 4;
                            oyaVar4.i0();
                            eVar2.presentFragment(oyaVar4);
                            return;
                        case 23:
                            oya oyaVar5 = new oya();
                            oyaVar5.w = (byte) 3;
                            oyaVar5.i0();
                            eVar2.presentFragment(oyaVar5);
                            return;
                        case 24:
                            oya oyaVar6 = new oya();
                            oyaVar6.w = (byte) 10;
                            oyaVar6.i0();
                            eVar2.presentFragment(oyaVar6);
                            return;
                        case 25:
                            oya oyaVar7 = new oya();
                            oyaVar7.w = (byte) 11;
                            oyaVar7.i0();
                            eVar2.presentFragment(oyaVar7);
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
            l19Var5 = l19Var133;
            l19Var6 = l19Var124;
            l19Var7 = l19Var126;
            l19Var8 = l19Var128;
            l19Var9 = null;
        }
        if (F(currentAccount, 0)) {
            l19Var10 = new l19(801, ki6.L0(2131746642), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            l19Var11 = new l19(802, ki6.L0(2131746651), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            l19Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            l19Var12 = new l19(803, ki6.L0(2131746608), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            l19Var12 = null;
        }
        if (F(currentAccount, i2)) {
            l19Var13 = new l19(804, ki6.L0(2131746656), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var13 = null;
        }
        if (F(currentAccount, 8)) {
            l19Var14 = new l19(805, ki6.L0(2131746606), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var14 = null;
        }
        if (F(currentAccount, 3)) {
            l19Var15 = new l19(806, ki6.L0(2131746636), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var15 = null;
        }
        if (F(currentAccount, 4)) {
            l19Var16 = new l19(807, ki6.L0(2131746627), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var16 = null;
        }
        if (F(currentAccount, 5)) {
            l19Var17 = new l19(808, ki6.L0(2131746620), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var17 = null;
        }
        if (F(currentAccount, 9)) {
            l19Var18 = new l19(809, ki6.L0(2131746669), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var18 = null;
        }
        if (F(currentAccount, 6)) {
            l19Var19 = new l19(810, ki6.L0(2131746631), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var19 = null;
        }
        if (F(currentAccount, 7)) {
            l19Var20 = new l19(811, ki6.L0(2131746666), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var20 = null;
        }
        if (F(currentAccount, 10)) {
            l19Var21 = new l19(812, ki6.L0(2131746664), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var21 = null;
        }
        if (F(currentAccount, 12)) {
            l19Var22 = new l19(813, ki6.L0(2131746648), ki6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ut8 ut8Var = new ut8(eVar2, 0, false);
                            ut8Var.A0();
                            eVar2.showDialog(ut8Var);
                            return;
                        case 1:
                            ut8 ut8Var2 = new ut8(eVar2, 11, false);
                            ut8Var2.A0();
                            eVar2.showDialog(ut8Var2);
                            return;
                        case 2:
                            ut8 ut8Var3 = new ut8(eVar2, 1, false);
                            ut8Var3.A0();
                            eVar2.showDialog(ut8Var3);
                            return;
                        case 3:
                            ut8 ut8Var4 = new ut8(eVar2, 2, false);
                            ut8Var4.A0();
                            eVar2.showDialog(ut8Var4);
                            return;
                        case 4:
                            ut8 ut8Var5 = new ut8(eVar2, 8, false);
                            ut8Var5.A0();
                            eVar2.showDialog(ut8Var5);
                            return;
                        case 5:
                            ut8 ut8Var6 = new ut8(eVar2, 3, false);
                            ut8Var6.A0();
                            eVar2.showDialog(ut8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ut8 ut8Var7 = new ut8(eVar2, 4, false);
                            ut8Var7.A0();
                            eVar2.showDialog(ut8Var7);
                            return;
                        case 8:
                            ut8 ut8Var8 = new ut8(eVar2, 5, false);
                            ut8Var8.A0();
                            eVar2.showDialog(ut8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ut8 ut8Var9 = new ut8(eVar2, 9, false);
                            ut8Var9.A0();
                            eVar2.showDialog(ut8Var9);
                            return;
                        case 11:
                            ut8 ut8Var10 = new ut8(eVar2, 6, false);
                            ut8Var10.A0();
                            eVar2.showDialog(ut8Var10);
                            return;
                        case 12:
                            ut8 ut8Var11 = new ut8(eVar2, 7, false);
                            ut8Var11.A0();
                            eVar2.showDialog(ut8Var11);
                            return;
                        case 13:
                            ut8 ut8Var12 = new ut8(eVar2, 10, false);
                            ut8Var12.A0();
                            eVar2.showDialog(ut8Var12);
                            return;
                        case 14:
                            ut8 ut8Var13 = new ut8(eVar2, 12, false);
                            ut8Var13.A0();
                            eVar2.showDialog(ut8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new jf6());
                            return;
                        case 16:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(3);
                            jf6Var2.b0(1);
                            return;
                        case 19:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.c0(3);
                            jf6Var3.b0(2);
                            return;
                        case 20:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.c0(28700);
                            jf6Var5.b0(16388);
                            return;
                        case 23:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            jf6Var6.c0(28700);
                            jf6Var6.b0(8200);
                            return;
                        case 24:
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(28700);
                            jf6Var7.b0(4112);
                            return;
                        case 25:
                            jf6 jf6Var8 = new jf6();
                            eVar2.presentFragment(jf6Var8);
                            jf6Var8.b0(360928);
                            return;
                        case 26:
                            jf6 jf6Var9 = new jf6();
                            eVar2.presentFragment(jf6Var9);
                            jf6Var9.c0(360928);
                            jf6Var9.b0(32);
                            return;
                        case 27:
                            jf6 jf6Var10 = new jf6();
                            eVar2.presentFragment(jf6Var10);
                            jf6Var10.c0(360928);
                            jf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            jf6 jf6Var11 = new jf6();
                            eVar2.presentFragment(jf6Var11);
                            jf6Var11.c0(360928);
                            jf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            l19Var22 = null;
        }
        l19 l19Var134 = new l19(900, ki6.L0(2131746710), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var134.h = "tg://settings/power-saving";
        l19 l19Var135 = new l19(901, ki6.L0(2131748568), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var135.h = "tg://settings/power-saving/stickers";
        l19 l19Var136 = new l19(902, ki6.L0(2131748580), null, ki6.L0(2131746710), ki6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var137 = new l19(903, ki6.L0(2131748582), null, ki6.L0(2131746710), ki6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var138 = new l19(904, ki6.L0(2131748573), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var138.h = "tg://settings/power-saving/emoji";
        l19 l19Var139 = new l19(905, ki6.L0(2131748580), null, ki6.L0(2131746710), ki6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var140 = new l19(906, ki6.L0(2131748579), null, ki6.L0(2131746710), ki6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var141 = new l19(907, ki6.L0(2131748582), null, ki6.L0(2131746710), ki6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var142 = new l19(908, ki6.L0(2131748574), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var142.h = "tg://settings/power-saving/effects";
        l19 l19Var143 = new l19(909, ki6.L0(2131748577), null, ki6.L0(2131746710), ki6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19Var143.h = "tg://settings/power-saving/background";
        l19 l19Var144 = new l19(910, ki6.L0(2131748565), null, ki6.L0(2131746710), ki6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        l19 l19Var145 = new l19(911, ki6.L0(2131748569), null, ki6.L0(2131746710), ki6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ut8 ut8Var = new ut8(eVar2, 0, false);
                        ut8Var.A0();
                        eVar2.showDialog(ut8Var);
                        return;
                    case 1:
                        ut8 ut8Var2 = new ut8(eVar2, 11, false);
                        ut8Var2.A0();
                        eVar2.showDialog(ut8Var2);
                        return;
                    case 2:
                        ut8 ut8Var3 = new ut8(eVar2, 1, false);
                        ut8Var3.A0();
                        eVar2.showDialog(ut8Var3);
                        return;
                    case 3:
                        ut8 ut8Var4 = new ut8(eVar2, 2, false);
                        ut8Var4.A0();
                        eVar2.showDialog(ut8Var4);
                        return;
                    case 4:
                        ut8 ut8Var5 = new ut8(eVar2, 8, false);
                        ut8Var5.A0();
                        eVar2.showDialog(ut8Var5);
                        return;
                    case 5:
                        ut8 ut8Var6 = new ut8(eVar2, 3, false);
                        ut8Var6.A0();
                        eVar2.showDialog(ut8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ut8 ut8Var7 = new ut8(eVar2, 4, false);
                        ut8Var7.A0();
                        eVar2.showDialog(ut8Var7);
                        return;
                    case 8:
                        ut8 ut8Var8 = new ut8(eVar2, 5, false);
                        ut8Var8.A0();
                        eVar2.showDialog(ut8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ut8 ut8Var9 = new ut8(eVar2, 9, false);
                        ut8Var9.A0();
                        eVar2.showDialog(ut8Var9);
                        return;
                    case 11:
                        ut8 ut8Var10 = new ut8(eVar2, 6, false);
                        ut8Var10.A0();
                        eVar2.showDialog(ut8Var10);
                        return;
                    case 12:
                        ut8 ut8Var11 = new ut8(eVar2, 7, false);
                        ut8Var11.A0();
                        eVar2.showDialog(ut8Var11);
                        return;
                    case 13:
                        ut8 ut8Var12 = new ut8(eVar2, 10, false);
                        ut8Var12.A0();
                        eVar2.showDialog(ut8Var12);
                        return;
                    case 14:
                        ut8 ut8Var13 = new ut8(eVar2, 12, false);
                        ut8Var13.A0();
                        eVar2.showDialog(ut8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new jf6());
                        return;
                    case 16:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(3);
                        jf6Var2.b0(1);
                        return;
                    case 19:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.c0(3);
                        jf6Var3.b0(2);
                        return;
                    case 20:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.c0(28700);
                        jf6Var5.b0(16388);
                        return;
                    case 23:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        jf6Var6.c0(28700);
                        jf6Var6.b0(8200);
                        return;
                    case 24:
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(28700);
                        jf6Var7.b0(4112);
                        return;
                    case 25:
                        jf6 jf6Var8 = new jf6();
                        eVar2.presentFragment(jf6Var8);
                        jf6Var8.b0(360928);
                        return;
                    case 26:
                        jf6 jf6Var9 = new jf6();
                        eVar2.presentFragment(jf6Var9);
                        jf6Var9.c0(360928);
                        jf6Var9.b0(32);
                        return;
                    case 27:
                        jf6 jf6Var10 = new jf6();
                        eVar2.presentFragment(jf6Var10);
                        jf6Var10.c0(360928);
                        jf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        jf6 jf6Var11 = new jf6();
                        eVar2.presentFragment(jf6Var11);
                        jf6Var11.c0(360928);
                        jf6Var11.b0(128);
                        return;
                }
            }
        });
        if (joa.e()) {
            l19Var23 = new l19(326, ki6.L0(2131748576), null, ki6.L0(2131746710), ki6.L0(2131748574), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.c0(360928);
                            jf6Var.b0(256);
                            return;
                        case 1:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(360928);
                            jf6Var2.b0(32768);
                            return;
                        case 2:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(1024);
                            return;
                        case 5:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.b0(2048);
                            return;
                        case 6:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            while (true) {
                                ArrayList arrayList = jf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((df6) arrayList.get(i3)).f) {
                                        jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(3);
                            jf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            tw8 tw8Var = new tw8();
                            tw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(tw8Var);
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
            l19Var23 = null;
        }
        l19 l19Var146 = new l19(912, ki6.L0(2131748570), null, ki6.L0(2131746710), ki6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19 l19Var147 = new l19(913, ki6.L0(2131748575), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var147.h = "tg://settings/power-saving/call-animations";
        l19 l19Var148 = new l19(214, ki6.L0(2131748578), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var148.h = "tg://settings/power-saving/videos";
        l19 l19Var149 = new l19(213, ki6.L0(2131748581), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var149.h = "tg://settings/power-saving/gifs";
        l19 l19Var150 = new l19(914, ki6.L0(2131748564), ki6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var150.h = "tg://settings/power-saving/transitions";
        l19 l19Var151 = new l19(400, ki6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var151.h = "tg://settings/language";
        l19 l19Var152 = new l19(405, ki6.L0(2131744961), ki6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var152.h = "tg://settings/language/show-button";
        if (oj7.s1(currentAccount).l4.s()) {
            l19 l19Var153 = new l19(406, ki6.L0(2131751317), ki6.L0(2131748775), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            jf6 jf6Var = new jf6();
                            eVar2.presentFragment(jf6Var);
                            jf6Var.c0(360928);
                            jf6Var.b0(256);
                            return;
                        case 1:
                            jf6 jf6Var2 = new jf6();
                            eVar2.presentFragment(jf6Var2);
                            jf6Var2.c0(360928);
                            jf6Var2.b0(32768);
                            return;
                        case 2:
                            jf6 jf6Var3 = new jf6();
                            eVar2.presentFragment(jf6Var3);
                            jf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            jf6 jf6Var4 = new jf6();
                            eVar2.presentFragment(jf6Var4);
                            jf6Var4.b0(1024);
                            return;
                        case 5:
                            jf6 jf6Var5 = new jf6();
                            eVar2.presentFragment(jf6Var5);
                            jf6Var5.b0(2048);
                            return;
                        case 6:
                            jf6 jf6Var6 = new jf6();
                            eVar2.presentFragment(jf6Var6);
                            while (true) {
                                ArrayList arrayList = jf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((df6) arrayList.get(i3)).f) {
                                        jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                            jf6 jf6Var7 = new jf6();
                            eVar2.presentFragment(jf6Var7);
                            jf6Var7.c0(3);
                            jf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            tw8 tw8Var = new tw8();
                            tw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(tw8Var);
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
            l19Var153.h = "tg://settings/language/do-not-translate";
            l19Var44 = l19Var153;
        }
        l19 l19Var154 = new l19(402, ki6.L0(2131753971), ki6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var154.h = "tg://settings/ask-question";
        l19 l19Var155 = new l19(403, ki6.L0(2131743798), ki6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var155.h = "tg://settings/faq";
        l19 l19Var156 = new l19(404, ki6.L0(2131746427), ki6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        jf6 jf6Var = new jf6();
                        eVar2.presentFragment(jf6Var);
                        jf6Var.c0(360928);
                        jf6Var.b0(256);
                        return;
                    case 1:
                        jf6 jf6Var2 = new jf6();
                        eVar2.presentFragment(jf6Var2);
                        jf6Var2.c0(360928);
                        jf6Var2.b0(32768);
                        return;
                    case 2:
                        jf6 jf6Var3 = new jf6();
                        eVar2.presentFragment(jf6Var3);
                        jf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        jf6 jf6Var4 = new jf6();
                        eVar2.presentFragment(jf6Var4);
                        jf6Var4.b0(1024);
                        return;
                    case 5:
                        jf6 jf6Var5 = new jf6();
                        eVar2.presentFragment(jf6Var5);
                        jf6Var5.b0(2048);
                        return;
                    case 6:
                        jf6 jf6Var6 = new jf6();
                        eVar2.presentFragment(jf6Var6);
                        while (true) {
                            ArrayList arrayList = jf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((df6) arrayList.get(i3)).f) {
                                    jf6Var6.b.j1(new qh(jf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ki6.M0(2131746425, null));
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
                        jf6 jf6Var7 = new jf6();
                        eVar2.presentFragment(jf6Var7);
                        jf6Var7.c0(3);
                        jf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        tw8 tw8Var = new tw8();
                        tw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(tw8Var);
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
        l19Var156.h = "tg://settings/privacy-policy";
        return new l19[]{l19Var24, l19Var25, l19Var26, l19Var27, l19Var28, l19Var29, l19Var30, l19Var31, l19Var32, l19Var33, l19Var34, l19Var35, l19Var36, l19Var37, l19Var38, l19Var39, l19Var40, l19Var, l19Var42, l19Var43, l19Var2, l19Var45, l19Var46, l19Var47, l19Var48, l19Var49, l19Var50, l19Var51, l19Var52, l19Var53, l19Var3, l19Var4, l19Var55, l19Var56, l19Var57, l19Var58, l19Var59, l19Var60, l19Var61, l19Var62, l19Var63, l19Var64, l19Var65, l19Var66, l19Var67, l19Var68, l19Var69, l19Var70, l19Var71, l19Var72, l19Var73, l19Var74, l19Var75, l19Var76, l19Var77, l19Var78, l19Var79, l19Var80, l19Var81, l19Var82, l19Var83, l19Var84, l19Var85, l19Var86, l19Var87, l19Var88, l19Var89, l19Var90, l19Var91, l19Var92, l19Var93, l19Var94, l19Var95, l19Var96, l19Var97, l19Var98, l19Var99, l19Var100, l19Var101, l19Var102, l19Var103, l19Var104, l19Var105, l19Var106, l19Var107, l19Var108, l19Var109, l19Var110, l19Var111, l19Var112, l19Var113, l19Var114, l19Var115, l19Var116, l19Var117, l19Var118, l19Var119, l19Var120, l19Var121, l19Var122, l19Var123, l19Var6, l19Var125, l19Var7, l19Var127, l19Var8, l19Var129, l19Var130, l19Var131, l19Var132, l19Var5, l19Var9, l19Var10, l19Var11, l19Var12, l19Var13, l19Var14, l19Var15, l19Var16, l19Var17, l19Var18, l19Var19, l19Var20, l19Var21, l19Var22, l19Var134, l19Var135, l19Var136, l19Var137, l19Var138, l19Var139, l19Var140, l19Var141, l19Var142, l19Var143, l19Var144, l19Var145, l19Var23, l19Var146, l19Var147, l19Var148, l19Var149, l19Var150, l19Var151, l19Var152, l19Var44, l19Var154, l19Var155, l19Var156};
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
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
            jo4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof l19) {
                ((l19) obj2).g = i;
            } else if (obj2 instanceof aj7) {
                ((aj7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        oj7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = oj7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(oj7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = ki6.M0(2131743796, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new u75(this, (byte) 23));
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
                    ((ProfileActivity) this.e).P.d.setText(ki6.M0(2131745111, null));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            f();
            return;
        }
        tr3 tr3Var = Utilities.g;
        zz8 zz8Var = new zz8(this, str, (byte) 4);
        this.y = zz8Var;
        tr3Var.c(zz8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        l19 l19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            l19[] l19VarArr = this.c;
            if (i >= l19VarArr.length) {
                break;
            }
            l19 l19Var2 = l19VarArr[i];
            if (l19Var2 != null) {
                hashMap.put(Integer.valueOf(l19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = oj7.e1().getStringSet("settingsSearchRecent2", null);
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
                        aj7 aj7Var = new aj7(readString, strArr, serializedData.readString(false));
                        aj7Var.d = readInt32;
                        arrayList.add(aj7Var);
                    } else if (readInt322 == 1 && (l19Var = (l19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, l19Var.f)) {
                        l19Var.g = readInt32;
                        arrayList.add(l19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new qs7(this, (byte) 11));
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
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        l19 l19Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((yl5) view).setText(ki6.M0(2131745103, null));
                    return;
                }
                return;
            }
            ((yb5) view).setText(ki6.M0(2131745116, null));
            return;
        }
        nla nlaVar = (nla) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                l19 l19Var2 = (l19) arrayList.get(i);
                if (i > 0) {
                    l19Var = (l19) this.r.get(i - 1);
                }
                if (l19Var != null && l19Var.e == l19Var2.e) {
                    i2 = 0;
                } else {
                    i2 = l19Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = l19Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                nlaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int i4 = zu2.i(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + i4);
            String[] strArr2 = ((aj7) this.s.get(i4)).b;
            if (i4 < this.r.size() - 1) {
                z2 = true;
            }
            nlaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof l19) {
                l19 l19Var3 = (l19) obj;
                String str = l19Var3.a;
                String[] strArr3 = l19Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                nlaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof aj7) {
                aj7 aj7Var = (aj7) obj;
                String str2 = aj7Var.a;
                String[] strArr4 = aj7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                nlaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int i5 = zu2.i(1, i, arrayList2);
        aj7 aj7Var2 = (aj7) this.d.get(i5);
        String str3 = aj7Var2.a;
        String[] strArr5 = aj7Var2.b;
        if (i5 < arrayList2.size() - 1) {
            z2 = true;
        }
        nlaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View nlaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                nlaVar = new yl5(context, 16);
            } else {
                nlaVar = new yb5(context, null);
            }
        } else {
            nlaVar = new nla(context);
        }
        nlaVar.setLayoutParams(new tg9(-1, -2));
        return new hh9(nlaVar);
    }
}
