package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class lp0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lp0(n49 n49Var, bk0 bk0Var, rvc rvcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = n49Var;
        this.c = bk0Var;
        this.f = rvcVar;
        this.d = activity;
        this.g = inputStorePaymentPurpose;
        this.b = list;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                cm.f3(new mp0(tL_error, (sp0) obj6, tLObject, (List) obj5, (bk0) obj4, (sp0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                cm.f3(new mp0(tL_error, (yvc) obj6, tLObject, (List) obj5, (bk0) obj4, (yvc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                ep7 ep7Var = (ep7) obj6;
                Activity activity = (Activity) obj5;
                ee eeVar = (ee) obj4;
                jr7 jr7Var = (jr7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ep7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        cm.f3(new pn7(activity, eeVar, (byte) 0));
                    }
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new qf(jr7Var, (byte) 2));
                    return;
                }
                cm.f3(new wm7(ep7Var, jr7Var, activity, eeVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                e08 e08Var = (e08) obj6;
                e08Var.getClass();
                cm.f3(new mp0((Object) e08Var, tL_error, (TLObject) obj5, tLObject, (Object) ((so1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((zu1) obj), (byte) 8));
                return;
            case 4:
                cm.f3(new mp0(tLObject, (n49) obj6, (bk0) obj4, (rvc) ((c45) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                cm.f3(new mp0(tLObject, (n49) obj6, (bk0) obj4, (rvc) ((ai2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final boc bocVar = (boc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final znc zncVar = (znc) obj3;
                final ju juVar = (ju) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bocVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                ju juVar2 = juVar;
                                znc zncVar2 = zncVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                boc bocVar2 = bocVar;
                                bocVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        bocVar2.O.remove(zncVar2);
                                        juVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        bocVar2.O.remove(zncVar2);
                                        juVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        cm.f3(new wm7(bocVar, storyItem, str, tL_textWithEntities, arrayList.get(0), zncVar, juVar, (byte) 22));
                        return;
                    }
                }
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        ju juVar2 = juVar;
                        znc zncVar2 = zncVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        boc bocVar2 = bocVar;
                        bocVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                bocVar2.O.remove(zncVar2);
                                juVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                bocVar2.O.remove(zncVar2);
                                juVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new mp0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public lp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
