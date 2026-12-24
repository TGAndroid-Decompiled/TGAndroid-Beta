package defpackage;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_convertToGigagroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class to0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public to0(jz8 jz8Var, pj0 pj0Var, vpc vpcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = jz8Var;
        this.c = pj0Var;
        this.f = vpcVar;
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
                bm.g3(new uo0(tL_error, (ap0) obj6, tLObject, (List) obj5, (pj0) obj4, (ap0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                bm.g3(new uo0(tL_error, (cqc) obj6, tLObject, (List) obj5, (pj0) obj4, (cqc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                bm.g3(new uo0((Object) ((bp6) obj6), tL_error, tLObject, (Object) ((Bundle) obj5), (Object) ((String) obj4), (Object) ((ue3) obj3), (Object) ((TLRPC.TL_codeSettings) obj2), (Object) ((TLMethod) obj), (byte) 7));
                return;
            case 3:
                pk7 pk7Var = (pk7) obj6;
                Activity activity = (Activity) obj5;
                de deVar = (de) obj4;
                vm7 vm7Var = (vm7) obj3;
                e eVar = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                pk7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        bm.g3(new bj7(activity, deVar, (byte) 0));
                    }
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new pf(vm7Var, (byte) 2));
                    return;
                }
                bm.g3(new li7(pk7Var, vm7Var, activity, deVar, tL_error, eVar, tLMethod_channels_convertToGigagroup, (byte) 1));
                return;
            case 4:
                hv7 hv7Var = (hv7) obj6;
                hv7Var.getClass();
                bm.g3(new uo0((Object) hv7Var, tL_error, (TLObject) obj5, (Object) tLObject, (Object) ((tn1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((au1) obj), (byte) 9));
                return;
            case 5:
                bm.g3(new uo0(tLObject, (jz8) obj6, (pj0) obj4, (vpc) ((f05) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                bm.g3(new uo0(tLObject, (jz8) obj6, (pj0) obj4, (vpc) ((xg2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 11));
                return;
            case 7:
                final bic bicVar = (bic) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final zhc zhcVar = (zhc) obj3;
                final hu huVar = (hu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bicVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                hu huVar2 = huVar;
                                zhc zhcVar2 = zhcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                bic bicVar2 = bicVar;
                                bicVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                        bicVar2.L.remove(zhcVar2);
                                        huVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                        bicVar2.L.remove(zhcVar2);
                                        huVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        bm.g3(new li7(bicVar, storyItem, str, tL_textWithEntities, arrayList.get(0), zhcVar, huVar, (byte) 21));
                        return;
                    }
                }
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        hu huVar2 = huVar;
                        zhc zhcVar2 = zhcVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        bic bicVar2 = bicVar;
                        bicVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                bicVar2.L.remove(zhcVar2);
                                huVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                bicVar2.L.remove(zhcVar2);
                                huVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new uo0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public to0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
