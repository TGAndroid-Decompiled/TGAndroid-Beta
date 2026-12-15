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
public class k19 extends dg9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public j19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public xz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public k19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (mj7.s1(i).N3() && !glc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && mj7.s1(i).G0.get(i2, -1) == -1) {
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

    public static j19[] I(final e eVar) {
        j19 j19Var;
        j19 j19Var2;
        j19 j19Var3;
        j19 j19Var4;
        j19 j19Var5;
        j19 j19Var6;
        j19 j19Var7;
        j19 j19Var8;
        j19 j19Var9;
        j19 j19Var10;
        int i;
        j19 j19Var11;
        int i2;
        j19 j19Var12;
        j19 j19Var13;
        j19 j19Var14;
        j19 j19Var15;
        j19 j19Var16;
        j19 j19Var17;
        j19 j19Var18;
        j19 j19Var19;
        j19 j19Var20;
        j19 j19Var21;
        j19 j19Var22;
        j19 j19Var23;
        final int currentAccount = eVar.getCurrentAccount();
        j19 j19Var24 = new j19(500, ii6.L0(2131751223), 0, new xz8(eVar, eVar.getResourceProvider(), (byte) 2));
        j19 j19Var25 = new j19(501, ii6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var25.h = "tg://settings/edit/change-number";
        j19 j19Var26 = new j19(502, ii6.L0(2131754461), 0, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var26.h = "tg://settings/edit/add-account";
        j19 j19Var27 = new j19(1, ii6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var27.h = "tg://settings/notifications";
        j19 j19Var28 = new j19(2, ii6.L0(2131747520), ii6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var28.h = "tg://settings/notifications/private-chats";
        j19 j19Var29 = new j19(3, ii6.L0(2131747549), ii6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 11));
        j19Var29.h = "tg://settings/notifications/groups";
        j19 j19Var30 = new j19(4, ii6.L0(2131747563), ii6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 23));
        j19Var30.h = "tg://settings/notifications/channels";
        j19 j19Var31 = new j19(5, ii6.L0(2131742833), "callsSectionRow", ii6.L0(2131747564), 2131232272, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var32 = new j19(6, ii6.L0(2131753719), "badgeNumberSection", ii6.L0(2131747564), 2131232272, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var33 = new j19(7, ii6.L0(2131748940), "inappSectionRow", ii6.L0(2131747564), 2131232272, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var34 = new j19(8, ii6.L0(2131751749), "contactJoinedRow", ii6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 28));
        j19Var34.h = "tg://settings/notifications/new-contacts";
        j19 j19Var35 = new j19(9, ii6.L0(2131746870), "pinnedMessageRow", ii6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var35.h = "tg://settings/notifications/pinned-messages";
        j19 j19Var36 = new j19(10, ii6.L0(2131745751), "resetNotificationsRow", ii6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var36.h = "tg://settings/notifications/reset";
        j19 j19Var37 = new j19(11, ii6.L0(2131747518), "notificationsServiceRow", ii6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19 j19Var38 = new j19(12, ii6.L0(2131747517), "notificationsServiceConnectionRow", ii6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19 j19Var39 = new j19(13, ii6.L0(2131745915), "repeatRow", ii6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19 j19Var40 = new j19(100, ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var40.h = "tg://settings/privacy";
        j19 j19Var41 = new j19(109, ii6.L0(2131743496), ii6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var41.h = "tg://settings/privacy/2sv";
        j19 j19Var42 = new j19(124, ii6.L0(2131753836), ii6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (glc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!glc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = ii6.M0(2131746399, null);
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
        j19Var42.h = "tg://settings/privacy/auto-delete";
        j19 j19Var43 = new j19(108, ii6.L0(2131747299), ii6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var43.h = "tg://settings/privacy/passcode";
        j19 j19Var44 = null;
        if (hoa.i1) {
            j19Var = j19Var41;
            j19Var2 = new j19(125, ii6.L0(2131751161), "emailLoginRow", ii6.L0(2131746415), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.c0(360928);
                            hf6Var.b0(256);
                            return;
                        case 1:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(360928);
                            hf6Var2.b0(32768);
                            return;
                        case 2:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(1024);
                            return;
                        case 5:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.b0(2048);
                            return;
                        case 6:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            while (true) {
                                ArrayList arrayList = hf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((bf6) arrayList.get(i3)).f) {
                                        hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(3);
                            hf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            rw8 rw8Var = new rw8();
                            rw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(rw8Var);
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
            j19Var2.h = "tg://settings/privacy/login-email";
        } else {
            j19Var = j19Var41;
            j19Var2 = null;
        }
        j19 j19Var45 = new j19(101, ii6.L0(2131753667), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var45.h = "tg://settings/privacy/blocked";
        j19 j19Var46 = new j19(110, ii6.L0(2131745185), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var46.h = "tg://settings/devices";
        j19 j19Var47 = new j19(105, ii6.L0(2131746434), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var47.h = "tg://settings/privacy/phone-number/";
        j19 j19Var48 = new j19(102, ii6.L0(2131746459), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var48.h = "tg://settings/privacy/last-seen";
        j19 j19Var49 = new j19(103, ii6.L0(2131746421), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var49.h = "tg://settings/privacy/profile-photos";
        j19 j19Var50 = new j19(104, ii6.L0(2131746481), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var50.h = "tg://settings/privacy/forwards";
        j19 j19Var51 = new j19(122, ii6.L0(2131746444), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var51.h = "tg://settings/privacy/calls/p2p";
        j19 j19Var52 = new j19(106, ii6.L0(2131752571), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var52.h = "tg://settings/privacy/calls";
        j19 j19Var53 = new j19(107, ii6.L0(2131746461), ii6.L0(2131746415), 2131232365, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var53.h = "tg://settings/privacy/invites";
        j19 j19Var54 = new j19(123, ii6.L0(2131746402), ii6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (glc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!glc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = ii6.M0(2131746399, null);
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
        j19Var54.h = "tg://settings/privacy/voice";
        if (mj7.s1(currentAccount).n4.U0.f()) {
            j19Var3 = j19Var54;
            j19Var4 = new j19(121, ii6.L0(2131754156), "newChatsRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                            if (glc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new lo6(i3));
                    }
                }
            });
            j19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            j19Var3 = j19Var54;
            j19Var4 = null;
        }
        j19 j19Var55 = new j19(112, ii6.L0(2131751555), "deleteAccountRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var55.h = "tg://settings/privacy/self-destruct";
        j19 j19Var56 = new j19(113, ii6.L0(2131746441), "paymentsClearRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        j19 j19Var57 = new j19(114, ii6.L0(2131742368), ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var57.h = "tg://settings/privacy/active-websites";
        j19 j19Var58 = new j19(115, ii6.L0(2131743852), "contactsDeleteRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        j19 j19Var59 = new j19(116, ii6.L0(2131743854), "contactsSyncRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        j19 j19Var60 = new j19(117, ii6.L0(2131743968), "contactsSuggestRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        j19 j19Var61 = new j19(118, ii6.L0(2131748407), "secretMapRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var61.h = "tg://settings/privacy/data-settings/map-provider";
        j19 j19Var62 = new j19(119, ii6.L0(2131745324), "secretWebpageRow", ii6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var62.h = "tg://settings/privacy/data-settings/link-previews";
        j19 j19Var63 = new j19(120, ii6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var63.h = "tg://settings/devices";
        j19 j19Var64 = new j19(121, ii6.L0(2131743764), "terminateAllSessionsRow", ii6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var64.h = "tg://settings/devices/terminate-sessions";
        j19 j19Var65 = new j19(122, ii6.L0(2131748635), ii6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var65.h = "tg://settings/devices/link-desktop";
        j19 j19Var66 = new j19(200, ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var66.h = "tg://settings/privacy/data-settings";
        j19 j19Var67 = new j19(201, ii6.L0(2131751635), "usageSectionRow", ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var68 = new j19(202, ii6.L0(2131744376), ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var68.h = "tg://settings/data/storage";
        j19 j19Var69 = new j19(203, ii6.L0(2131748781), "keepMediaRow", ii6.L0(2131751636), ii6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var70 = new j19(204, ii6.L0(2131752034), "cacheRow", ii6.L0(2131751636), ii6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var71 = new j19(205, ii6.L0(2131748492), "databaseRow", ii6.L0(2131751636), ii6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var72 = new j19(206, ii6.L0(2131748009), ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var72.h = "tg://settings/data/usage";
        j19 j19Var73 = new j19(207, ii6.L0(2131753753), "mediaDownloadSectionRow", ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var74 = new j19(208, ii6.L0(2131742341), ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var75 = new j19(209, ii6.L0(2131742343), ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var76 = new j19(210, ii6.L0(2131742342), ii6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var77 = new j19(211, ii6.L0(2131745750), "resetDownloadRow", ii6.L0(2131751636), 2131232032, new i19(eVar, (byte) 0));
        j19Var77.h = "tg://settings/data/auto-download/reset";
        j19 j19Var78 = new j19(215, ii6.L0(2131743994), "streamSectionRow", ii6.L0(2131751636), 2131232032, new i19(eVar, (byte) 1));
        j19 j19Var79 = new j19(216, ii6.L0(2131751103), "enableStreamRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 7));
        j19 j19Var80 = new j19(217, ii6.L0(2131752571), "callsSectionRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 8));
        j19 j19Var81 = new j19(218, ii6.L0(2131742783), "useLessDataForCallsRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 9));
        j19Var81.h = "tg://settings/data/use-less-data";
        j19 j19Var82 = new j19(219, ii6.L0(2131742812), "quickRepliesRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 10));
        j19 j19Var83 = new j19(220, ii6.L0(2131746243), ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 12));
        j19Var83.h = "tg://settings/data/proxy";
        j19 j19Var84 = new j19(111, ii6.L0(2131746485), "clearDraftsRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 13));
        j19Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        j19 j19Var85 = new j19(222, ii6.L0(2131745569), "saveToGallerySectionRow", ii6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 14));
        j19 j19Var86 = new j19(223, ii6.L0(2131745559), "saveToGalleryPeerRow", ii6.L0(2131751636), ii6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 15));
        j19Var86.h = "tg://settings/data/save-to-photos/chats";
        j19 j19Var87 = new j19(224, ii6.L0(2131745566), "saveToGalleryGroupsRow", ii6.L0(2131751636), ii6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 16));
        j19Var87.h = "tg://settings/data/save-to-photos/groups";
        j19 j19Var88 = new j19(225, ii6.L0(2131745568), "saveToGalleryChannelsRow", ii6.L0(2131751636), ii6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 18));
        j19Var88.h = "tg://settings/data/save-to-photos/channels";
        j19 j19Var89 = new j19(300, ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 19));
        j19Var89.h = "tg://settings/appearance/themes";
        j19 j19Var90 = new j19(301, ii6.L0(2131743747), "textSizeHeaderRow", ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 20));
        j19Var90.h = "tg://settings/appearance/text-size";
        j19 j19Var91 = new j19(302, ii6.L0(2131752525), ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 21));
        j19Var91.h = "tg://settings/appearance/wallpapers";
        j19 j19Var92 = new j19(303, ii6.L0(2131745172), null, ii6.L0(2131752169), ii6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 22));
        j19 j19Var93 = new j19(304, ii6.L0(2131745747), "resetRow", ii6.L0(2131752169), ii6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 24));
        j19 j19Var94 = new j19(306, ii6.L0(2131751970), "themeHeaderRow", ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 25));
        j19 j19Var95 = new j19(319, ii6.L0(2131752853), null, ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 26));
        j19 j19Var96 = new j19(320, ii6.L0(2131751671), "createNewThemeRow", ii6.L0(2131752169), ii6.L0(2131752853), 2131232034, new hh0(eVar, (byte) 27));
        j19Var96.h = "tg://settings/appearance/themes/create";
        j19 j19Var97 = new j19(321, ii6.L0(2131752815), "bubbleRadiusHeaderRow", ii6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 29));
        j19Var97.h = "tg://settings/appearance/message-corners";
        j19 j19Var98 = new j19(322, ii6.L0(2131752184), "chatListHeaderRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var99 = new j19(323, ii6.L0(2131752181), "swipeGestureHeaderRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var100 = new j19(324, ii6.L0(2131754225), "appIconHeaderRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var100.h = "tg://settings/appearance/app-icon";
        j19 j19Var101 = new j19(305, ii6.L0(2131753770), ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var102 = new j19(328, ii6.L0(2131747895), "nextMediaTapRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var102.h = "tg://settings/appearance/tap-for-next-media";
        j19 j19Var103 = new j19(327, ii6.L0(2131746069), "raiseToListenRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var103.h = "tg://settings/data/raise-to-listen";
        j19 j19Var104 = new j19(310, ii6.L0(2131746067), "raiseToSpeakRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var104.h = "tg://settings/data/raise-to-speak";
        j19 j19Var105 = new j19(326, ii6.L0(2131747074), "pauseOnMediaRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var105.h = "tg://settings/data/pause-music";
        j19 j19Var106 = new j19(325, ii6.L0(2131748150), "bluetoothScoRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var107 = new j19(308, ii6.L0(2131751397), "directShareRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var108 = new j19(311, ii6.L0(2131745266), "sendByEnterRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var109 = new j19(318, ii6.L0(2131751326), "distanceRow", ii6.L0(2131752169), 2131232034, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var110 = new j19(1000, ii6.L0(2131744864), ii6.L0(2131752169), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var111 = new j19(1001, ii6.L0(2131744861), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var112 = new j19(1002, ii6.L0(2131744895), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var113 = new j19(1003, ii6.L0(2131744869), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var114 = new j19(1004, ii6.L0(2131744877), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var115 = new j19(1005, ii6.L0(2131744896), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var116 = new j19(1006, ii6.L0(2131744894), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var117 = new j19(1007, ii6.L0(2131744838), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var118 = new j19(1008, ii6.L0(2131744836), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var119 = new j19(1009, ii6.L0(2131744840), null, ii6.L0(2131752169), ii6.L0(2131744864), 2131232047, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var120 = new j19(600, ii6.L0(2131744417), 2131232048, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var120.h = "tg://settings/appearance/stickers-and-emoji";
        j19 j19Var121 = new j19(601, ii6.L0(2131743958), "suggestRow", ii6.L0(2131744417), 2131232048, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var122 = new j19(602, ii6.L0(2131750792), "featuredStickersHeaderRow", ii6.L0(2131744417), 2131232048, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19 j19Var123 = new j19(603, ii6.L0(2131748397), null, ii6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var124 = new j19(604, ii6.L0(2131754113), null, ii6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        j19 j19Var125 = new j19(605, ii6.L0(2131754118), null, ii6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var126 = new j19(606, ii6.L0(2131748752), "largeEmojiRow", ii6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        j19 j19Var127 = new j19(607, ii6.L0(2131748440), null, ii6.L0(2131746710), ii6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19 j19Var128 = new j19(608, ii6.L0(2131751155), null, ii6.L0(2131744417), 2131231519, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        j19 j19Var129 = new j19(609, ii6.L0(2131743972), "suggestAnimatedEmojiRow", ii6.L0(2131744417), ii6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        j19 j19Var130 = new j19(610, ii6.L0(2131750794), "featuredStickersHeaderRow", ii6.L0(2131744417), ii6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (glc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new lo6(i3));
                }
            }
        });
        j19 j19Var131 = new j19(611, ii6.L0(2131751309), null, ii6.L0(2131744417), 2131232048, new i19(eVar, (byte) 2));
        j19Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        j19 j19Var132 = new j19(700, ii6.L0(2131750650), null, 2131232036, new hh0(eVar, (byte) 17));
        j19Var132.h = "tg://settings/folders";
        j19 j19Var133 = new j19(701, ii6.L0(2131751675), "createFilterRow", ii6.L0(2131750650), 2131232036, new Runnable() {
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
                        qs9.n(0, eVar2);
                        return;
                    case 3:
                        qs9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new mya());
                        return;
                    case 15:
                        eVar2.presentFragment(new mya());
                        return;
                    case 16:
                        eVar2.presentFragment(new mya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        mya myaVar = new mya();
                        myaVar.w = (byte) 6;
                        myaVar.i0();
                        eVar2.presentFragment(myaVar);
                        return;
                    case 19:
                        mya myaVar2 = new mya();
                        myaVar2.w = (byte) 2;
                        myaVar2.i0();
                        eVar2.presentFragment(myaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        mya myaVar3 = new mya();
                        myaVar3.w = (byte) 1;
                        myaVar3.i0();
                        eVar2.presentFragment(myaVar3);
                        return;
                    case 22:
                        mya myaVar4 = new mya();
                        myaVar4.w = (byte) 4;
                        myaVar4.i0();
                        eVar2.presentFragment(myaVar4);
                        return;
                    case 23:
                        mya myaVar5 = new mya();
                        myaVar5.w = (byte) 3;
                        myaVar5.i0();
                        eVar2.presentFragment(myaVar5);
                        return;
                    case 24:
                        mya myaVar6 = new mya();
                        myaVar6.w = (byte) 10;
                        myaVar6.i0();
                        eVar2.presentFragment(myaVar6);
                        return;
                    case 25:
                        mya myaVar7 = new mya();
                        myaVar7.w = (byte) 11;
                        myaVar7.i0();
                        eVar2.presentFragment(myaVar7);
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
        j19Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            j19Var5 = j19Var133;
            j19Var6 = j19Var124;
            j19Var7 = j19Var126;
            j19Var8 = j19Var128;
            j19Var9 = new j19(800, ii6.L0(2131743787), 2131232372, new Runnable() {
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
                            qs9.n(0, eVar2);
                            return;
                        case 3:
                            qs9.n(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new mya());
                            return;
                        case 15:
                            eVar2.presentFragment(new mya());
                            return;
                        case 16:
                            eVar2.presentFragment(new mya());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            mya myaVar = new mya();
                            myaVar.w = (byte) 6;
                            myaVar.i0();
                            eVar2.presentFragment(myaVar);
                            return;
                        case 19:
                            mya myaVar2 = new mya();
                            myaVar2.w = (byte) 2;
                            myaVar2.i0();
                            eVar2.presentFragment(myaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            mya myaVar3 = new mya();
                            myaVar3.w = (byte) 1;
                            myaVar3.i0();
                            eVar2.presentFragment(myaVar3);
                            return;
                        case 22:
                            mya myaVar4 = new mya();
                            myaVar4.w = (byte) 4;
                            myaVar4.i0();
                            eVar2.presentFragment(myaVar4);
                            return;
                        case 23:
                            mya myaVar5 = new mya();
                            myaVar5.w = (byte) 3;
                            myaVar5.i0();
                            eVar2.presentFragment(myaVar5);
                            return;
                        case 24:
                            mya myaVar6 = new mya();
                            myaVar6.w = (byte) 10;
                            myaVar6.i0();
                            eVar2.presentFragment(myaVar6);
                            return;
                        case 25:
                            mya myaVar7 = new mya();
                            myaVar7.w = (byte) 11;
                            myaVar7.i0();
                            eVar2.presentFragment(myaVar7);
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
            j19Var5 = j19Var133;
            j19Var6 = j19Var124;
            j19Var7 = j19Var126;
            j19Var8 = j19Var128;
            j19Var9 = null;
        }
        if (F(currentAccount, 0)) {
            j19Var10 = new j19(801, ii6.L0(2131746642), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            j19Var11 = new j19(802, ii6.L0(2131746651), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            j19Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            j19Var12 = new j19(803, ii6.L0(2131746608), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            j19Var12 = null;
        }
        if (F(currentAccount, i2)) {
            j19Var13 = new j19(804, ii6.L0(2131746656), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var13 = null;
        }
        if (F(currentAccount, 8)) {
            j19Var14 = new j19(805, ii6.L0(2131746606), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var14 = null;
        }
        if (F(currentAccount, 3)) {
            j19Var15 = new j19(806, ii6.L0(2131746636), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var15 = null;
        }
        if (F(currentAccount, 4)) {
            j19Var16 = new j19(807, ii6.L0(2131746627), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var16 = null;
        }
        if (F(currentAccount, 5)) {
            j19Var17 = new j19(808, ii6.L0(2131746620), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var17 = null;
        }
        if (F(currentAccount, 9)) {
            j19Var18 = new j19(809, ii6.L0(2131746669), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var18 = null;
        }
        if (F(currentAccount, 6)) {
            j19Var19 = new j19(810, ii6.L0(2131746631), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var19 = null;
        }
        if (F(currentAccount, 7)) {
            j19Var20 = new j19(811, ii6.L0(2131746666), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var20 = null;
        }
        if (F(currentAccount, 10)) {
            j19Var21 = new j19(812, ii6.L0(2131746664), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var21 = null;
        }
        if (F(currentAccount, 12)) {
            j19Var22 = new j19(813, ii6.L0(2131746648), ii6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            st8 st8Var = new st8(eVar2, 0, false);
                            st8Var.A0();
                            eVar2.showDialog(st8Var);
                            return;
                        case 1:
                            st8 st8Var2 = new st8(eVar2, 11, false);
                            st8Var2.A0();
                            eVar2.showDialog(st8Var2);
                            return;
                        case 2:
                            st8 st8Var3 = new st8(eVar2, 1, false);
                            st8Var3.A0();
                            eVar2.showDialog(st8Var3);
                            return;
                        case 3:
                            st8 st8Var4 = new st8(eVar2, 2, false);
                            st8Var4.A0();
                            eVar2.showDialog(st8Var4);
                            return;
                        case 4:
                            st8 st8Var5 = new st8(eVar2, 8, false);
                            st8Var5.A0();
                            eVar2.showDialog(st8Var5);
                            return;
                        case 5:
                            st8 st8Var6 = new st8(eVar2, 3, false);
                            st8Var6.A0();
                            eVar2.showDialog(st8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            st8 st8Var7 = new st8(eVar2, 4, false);
                            st8Var7.A0();
                            eVar2.showDialog(st8Var7);
                            return;
                        case 8:
                            st8 st8Var8 = new st8(eVar2, 5, false);
                            st8Var8.A0();
                            eVar2.showDialog(st8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            st8 st8Var9 = new st8(eVar2, 9, false);
                            st8Var9.A0();
                            eVar2.showDialog(st8Var9);
                            return;
                        case 11:
                            st8 st8Var10 = new st8(eVar2, 6, false);
                            st8Var10.A0();
                            eVar2.showDialog(st8Var10);
                            return;
                        case 12:
                            st8 st8Var11 = new st8(eVar2, 7, false);
                            st8Var11.A0();
                            eVar2.showDialog(st8Var11);
                            return;
                        case 13:
                            st8 st8Var12 = new st8(eVar2, 10, false);
                            st8Var12.A0();
                            eVar2.showDialog(st8Var12);
                            return;
                        case 14:
                            st8 st8Var13 = new st8(eVar2, 12, false);
                            st8Var13.A0();
                            eVar2.showDialog(st8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new hf6());
                            return;
                        case 16:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(3);
                            hf6Var2.b0(1);
                            return;
                        case 19:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.c0(3);
                            hf6Var3.b0(2);
                            return;
                        case 20:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.c0(28700);
                            hf6Var5.b0(16388);
                            return;
                        case 23:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            hf6Var6.c0(28700);
                            hf6Var6.b0(8200);
                            return;
                        case 24:
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(28700);
                            hf6Var7.b0(4112);
                            return;
                        case 25:
                            hf6 hf6Var8 = new hf6();
                            eVar2.presentFragment(hf6Var8);
                            hf6Var8.b0(360928);
                            return;
                        case 26:
                            hf6 hf6Var9 = new hf6();
                            eVar2.presentFragment(hf6Var9);
                            hf6Var9.c0(360928);
                            hf6Var9.b0(32);
                            return;
                        case 27:
                            hf6 hf6Var10 = new hf6();
                            eVar2.presentFragment(hf6Var10);
                            hf6Var10.c0(360928);
                            hf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            hf6 hf6Var11 = new hf6();
                            eVar2.presentFragment(hf6Var11);
                            hf6Var11.c0(360928);
                            hf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            j19Var22 = null;
        }
        j19 j19Var134 = new j19(900, ii6.L0(2131746710), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var134.h = "tg://settings/power-saving";
        j19 j19Var135 = new j19(901, ii6.L0(2131748568), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var135.h = "tg://settings/power-saving/stickers";
        j19 j19Var136 = new j19(902, ii6.L0(2131748580), null, ii6.L0(2131746710), ii6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var137 = new j19(903, ii6.L0(2131748582), null, ii6.L0(2131746710), ii6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var138 = new j19(904, ii6.L0(2131748573), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var138.h = "tg://settings/power-saving/emoji";
        j19 j19Var139 = new j19(905, ii6.L0(2131748580), null, ii6.L0(2131746710), ii6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var140 = new j19(906, ii6.L0(2131748579), null, ii6.L0(2131746710), ii6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var141 = new j19(907, ii6.L0(2131748582), null, ii6.L0(2131746710), ii6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var142 = new j19(908, ii6.L0(2131748574), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var142.h = "tg://settings/power-saving/effects";
        j19 j19Var143 = new j19(909, ii6.L0(2131748577), null, ii6.L0(2131746710), ii6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19Var143.h = "tg://settings/power-saving/background";
        j19 j19Var144 = new j19(910, ii6.L0(2131748565), null, ii6.L0(2131746710), ii6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        j19 j19Var145 = new j19(911, ii6.L0(2131748569), null, ii6.L0(2131746710), ii6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        st8 st8Var = new st8(eVar2, 0, false);
                        st8Var.A0();
                        eVar2.showDialog(st8Var);
                        return;
                    case 1:
                        st8 st8Var2 = new st8(eVar2, 11, false);
                        st8Var2.A0();
                        eVar2.showDialog(st8Var2);
                        return;
                    case 2:
                        st8 st8Var3 = new st8(eVar2, 1, false);
                        st8Var3.A0();
                        eVar2.showDialog(st8Var3);
                        return;
                    case 3:
                        st8 st8Var4 = new st8(eVar2, 2, false);
                        st8Var4.A0();
                        eVar2.showDialog(st8Var4);
                        return;
                    case 4:
                        st8 st8Var5 = new st8(eVar2, 8, false);
                        st8Var5.A0();
                        eVar2.showDialog(st8Var5);
                        return;
                    case 5:
                        st8 st8Var6 = new st8(eVar2, 3, false);
                        st8Var6.A0();
                        eVar2.showDialog(st8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        st8 st8Var7 = new st8(eVar2, 4, false);
                        st8Var7.A0();
                        eVar2.showDialog(st8Var7);
                        return;
                    case 8:
                        st8 st8Var8 = new st8(eVar2, 5, false);
                        st8Var8.A0();
                        eVar2.showDialog(st8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        st8 st8Var9 = new st8(eVar2, 9, false);
                        st8Var9.A0();
                        eVar2.showDialog(st8Var9);
                        return;
                    case 11:
                        st8 st8Var10 = new st8(eVar2, 6, false);
                        st8Var10.A0();
                        eVar2.showDialog(st8Var10);
                        return;
                    case 12:
                        st8 st8Var11 = new st8(eVar2, 7, false);
                        st8Var11.A0();
                        eVar2.showDialog(st8Var11);
                        return;
                    case 13:
                        st8 st8Var12 = new st8(eVar2, 10, false);
                        st8Var12.A0();
                        eVar2.showDialog(st8Var12);
                        return;
                    case 14:
                        st8 st8Var13 = new st8(eVar2, 12, false);
                        st8Var13.A0();
                        eVar2.showDialog(st8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new hf6());
                        return;
                    case 16:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(3);
                        hf6Var2.b0(1);
                        return;
                    case 19:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.c0(3);
                        hf6Var3.b0(2);
                        return;
                    case 20:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.c0(28700);
                        hf6Var5.b0(16388);
                        return;
                    case 23:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        hf6Var6.c0(28700);
                        hf6Var6.b0(8200);
                        return;
                    case 24:
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(28700);
                        hf6Var7.b0(4112);
                        return;
                    case 25:
                        hf6 hf6Var8 = new hf6();
                        eVar2.presentFragment(hf6Var8);
                        hf6Var8.b0(360928);
                        return;
                    case 26:
                        hf6 hf6Var9 = new hf6();
                        eVar2.presentFragment(hf6Var9);
                        hf6Var9.c0(360928);
                        hf6Var9.b0(32);
                        return;
                    case 27:
                        hf6 hf6Var10 = new hf6();
                        eVar2.presentFragment(hf6Var10);
                        hf6Var10.c0(360928);
                        hf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        hf6 hf6Var11 = new hf6();
                        eVar2.presentFragment(hf6Var11);
                        hf6Var11.c0(360928);
                        hf6Var11.b0(128);
                        return;
                }
            }
        });
        if (hoa.e()) {
            j19Var23 = new j19(326, ii6.L0(2131748576), null, ii6.L0(2131746710), ii6.L0(2131748574), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.c0(360928);
                            hf6Var.b0(256);
                            return;
                        case 1:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(360928);
                            hf6Var2.b0(32768);
                            return;
                        case 2:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(1024);
                            return;
                        case 5:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.b0(2048);
                            return;
                        case 6:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            while (true) {
                                ArrayList arrayList = hf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((bf6) arrayList.get(i3)).f) {
                                        hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(3);
                            hf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            rw8 rw8Var = new rw8();
                            rw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(rw8Var);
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
            j19Var23 = null;
        }
        j19 j19Var146 = new j19(912, ii6.L0(2131748570), null, ii6.L0(2131746710), ii6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19 j19Var147 = new j19(913, ii6.L0(2131748575), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var147.h = "tg://settings/power-saving/call-animations";
        j19 j19Var148 = new j19(214, ii6.L0(2131748578), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var148.h = "tg://settings/power-saving/videos";
        j19 j19Var149 = new j19(213, ii6.L0(2131748581), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var149.h = "tg://settings/power-saving/gifs";
        j19 j19Var150 = new j19(914, ii6.L0(2131748564), ii6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var150.h = "tg://settings/power-saving/transitions";
        j19 j19Var151 = new j19(400, ii6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var151.h = "tg://settings/language";
        j19 j19Var152 = new j19(405, ii6.L0(2131744961), ii6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var152.h = "tg://settings/language/show-button";
        if (mj7.s1(currentAccount).l4.s()) {
            j19 j19Var153 = new j19(406, ii6.L0(2131751317), ii6.L0(2131748775), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            hf6 hf6Var = new hf6();
                            eVar2.presentFragment(hf6Var);
                            hf6Var.c0(360928);
                            hf6Var.b0(256);
                            return;
                        case 1:
                            hf6 hf6Var2 = new hf6();
                            eVar2.presentFragment(hf6Var2);
                            hf6Var2.c0(360928);
                            hf6Var2.b0(32768);
                            return;
                        case 2:
                            hf6 hf6Var3 = new hf6();
                            eVar2.presentFragment(hf6Var3);
                            hf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            hf6 hf6Var4 = new hf6();
                            eVar2.presentFragment(hf6Var4);
                            hf6Var4.b0(1024);
                            return;
                        case 5:
                            hf6 hf6Var5 = new hf6();
                            eVar2.presentFragment(hf6Var5);
                            hf6Var5.b0(2048);
                            return;
                        case 6:
                            hf6 hf6Var6 = new hf6();
                            eVar2.presentFragment(hf6Var6);
                            while (true) {
                                ArrayList arrayList = hf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((bf6) arrayList.get(i3)).f) {
                                        hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                            hf6 hf6Var7 = new hf6();
                            eVar2.presentFragment(hf6Var7);
                            hf6Var7.c0(3);
                            hf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            rw8 rw8Var = new rw8();
                            rw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(rw8Var);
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
            j19Var153.h = "tg://settings/language/do-not-translate";
            j19Var44 = j19Var153;
        }
        j19 j19Var154 = new j19(402, ii6.L0(2131753971), ii6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var154.h = "tg://settings/ask-question";
        j19 j19Var155 = new j19(403, ii6.L0(2131743798), ii6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var155.h = "tg://settings/faq";
        j19 j19Var156 = new j19(404, ii6.L0(2131746427), ii6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        hf6 hf6Var = new hf6();
                        eVar2.presentFragment(hf6Var);
                        hf6Var.c0(360928);
                        hf6Var.b0(256);
                        return;
                    case 1:
                        hf6 hf6Var2 = new hf6();
                        eVar2.presentFragment(hf6Var2);
                        hf6Var2.c0(360928);
                        hf6Var2.b0(32768);
                        return;
                    case 2:
                        hf6 hf6Var3 = new hf6();
                        eVar2.presentFragment(hf6Var3);
                        hf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        hf6 hf6Var4 = new hf6();
                        eVar2.presentFragment(hf6Var4);
                        hf6Var4.b0(1024);
                        return;
                    case 5:
                        hf6 hf6Var5 = new hf6();
                        eVar2.presentFragment(hf6Var5);
                        hf6Var5.b0(2048);
                        return;
                    case 6:
                        hf6 hf6Var6 = new hf6();
                        eVar2.presentFragment(hf6Var6);
                        while (true) {
                            ArrayList arrayList = hf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((bf6) arrayList.get(i3)).f) {
                                    hf6Var6.b.j1(new qh(hf6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), ii6.M0(2131746425, null));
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
                        hf6 hf6Var7 = new hf6();
                        eVar2.presentFragment(hf6Var7);
                        hf6Var7.c0(3);
                        hf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        rw8 rw8Var = new rw8();
                        rw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(rw8Var);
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
        j19Var156.h = "tg://settings/privacy-policy";
        return new j19[]{j19Var24, j19Var25, j19Var26, j19Var27, j19Var28, j19Var29, j19Var30, j19Var31, j19Var32, j19Var33, j19Var34, j19Var35, j19Var36, j19Var37, j19Var38, j19Var39, j19Var40, j19Var, j19Var42, j19Var43, j19Var2, j19Var45, j19Var46, j19Var47, j19Var48, j19Var49, j19Var50, j19Var51, j19Var52, j19Var53, j19Var3, j19Var4, j19Var55, j19Var56, j19Var57, j19Var58, j19Var59, j19Var60, j19Var61, j19Var62, j19Var63, j19Var64, j19Var65, j19Var66, j19Var67, j19Var68, j19Var69, j19Var70, j19Var71, j19Var72, j19Var73, j19Var74, j19Var75, j19Var76, j19Var77, j19Var78, j19Var79, j19Var80, j19Var81, j19Var82, j19Var83, j19Var84, j19Var85, j19Var86, j19Var87, j19Var88, j19Var89, j19Var90, j19Var91, j19Var92, j19Var93, j19Var94, j19Var95, j19Var96, j19Var97, j19Var98, j19Var99, j19Var100, j19Var101, j19Var102, j19Var103, j19Var104, j19Var105, j19Var106, j19Var107, j19Var108, j19Var109, j19Var110, j19Var111, j19Var112, j19Var113, j19Var114, j19Var115, j19Var116, j19Var117, j19Var118, j19Var119, j19Var120, j19Var121, j19Var122, j19Var123, j19Var6, j19Var125, j19Var7, j19Var127, j19Var8, j19Var129, j19Var130, j19Var131, j19Var132, j19Var5, j19Var9, j19Var10, j19Var11, j19Var12, j19Var13, j19Var14, j19Var15, j19Var16, j19Var17, j19Var18, j19Var19, j19Var20, j19Var21, j19Var22, j19Var134, j19Var135, j19Var136, j19Var137, j19Var138, j19Var139, j19Var140, j19Var141, j19Var142, j19Var143, j19Var144, j19Var145, j19Var23, j19Var146, j19Var147, j19Var148, j19Var149, j19Var150, j19Var151, j19Var152, j19Var44, j19Var154, j19Var155, j19Var156};
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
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
            if (obj2 instanceof j19) {
                ((j19) obj2).g = i;
            } else if (obj2 instanceof yi7) {
                ((yi7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        mj7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = mj7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(mj7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = ii6.M0(2131743796, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new s75(this, (byte) 23));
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
                    ((ProfileActivity) this.e).P.d.setText(ii6.M0(2131745111, null));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            f();
            return;
        }
        tr3 tr3Var = Utilities.g;
        xz8 xz8Var = new xz8(this, str, (byte) 4);
        this.y = xz8Var;
        tr3Var.c(xz8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        j19 j19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            j19[] j19VarArr = this.c;
            if (i >= j19VarArr.length) {
                break;
            }
            j19 j19Var2 = j19VarArr[i];
            if (j19Var2 != null) {
                hashMap.put(Integer.valueOf(j19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = mj7.e1().getStringSet("settingsSearchRecent2", null);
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
                        yi7 yi7Var = new yi7(readString, strArr, serializedData.readString(false));
                        yi7Var.d = readInt32;
                        arrayList.add(yi7Var);
                    } else if (readInt322 == 1 && (j19Var = (j19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, j19Var.f)) {
                        j19Var.g = readInt32;
                        arrayList.add(j19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new os7(this, (byte) 11));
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        j19 j19Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((wl5) view).setText(ii6.M0(2131745103, null));
                    return;
                }
                return;
            }
            ((vb5) view).setText(ii6.M0(2131745116, null));
            return;
        }
        lla llaVar = (lla) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                j19 j19Var2 = (j19) arrayList.get(i);
                if (i > 0) {
                    j19Var = (j19) this.r.get(i - 1);
                }
                if (j19Var != null && j19Var.e == j19Var2.e) {
                    i2 = 0;
                } else {
                    i2 = j19Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = j19Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                llaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int i4 = zu2.i(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + i4);
            String[] strArr2 = ((yi7) this.s.get(i4)).b;
            if (i4 < this.r.size() - 1) {
                z2 = true;
            }
            llaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof j19) {
                j19 j19Var3 = (j19) obj;
                String str = j19Var3.a;
                String[] strArr3 = j19Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                llaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof yi7) {
                yi7 yi7Var = (yi7) obj;
                String str2 = yi7Var.a;
                String[] strArr4 = yi7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                llaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int i5 = zu2.i(1, i, arrayList2);
        yi7 yi7Var2 = (yi7) this.d.get(i5);
        String str3 = yi7Var2.a;
        String[] strArr5 = yi7Var2.b;
        if (i5 < arrayList2.size() - 1) {
            z2 = true;
        }
        llaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View llaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                llaVar = new wl5(context, 16);
            } else {
                llaVar = new vb5(context, null);
            }
        } else {
            llaVar = new lla(context);
        }
        llaVar.setLayoutParams(new rg9(-1, -2));
        return new fh9(llaVar);
    }
}
