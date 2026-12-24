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
public final class lq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lq0(b69 b69Var, bl0 bl0Var, dyc dycVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = b69Var;
        this.c = bl0Var;
        this.f = dycVar;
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
                cn.g3(new mq0(tL_error, (sq0) obj6, tLObject, (List) obj5, (bl0) obj4, (sq0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                cn.g3(new mq0(tL_error, (kyc) obj6, tLObject, (List) obj5, (bl0) obj4, (kyc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                cn.g3(new mq0((Object) ((dv6) obj6), tL_error, tLObject, (Object) ((Bundle) obj5), (Object) ((String) obj4), (Object) ((b73) obj3), (Object) ((TLRPC.TL_codeSettings) obj2), (Object) ((TLMethod) obj), (byte) 7));
                return;
            case 3:
                pq7 pq7Var = (pq7) obj6;
                Activity activity = (Activity) obj5;
                ef efVar = (ef) obj4;
                vs7 vs7Var = (vs7) obj3;
                e eVar = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                pq7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        cn.g3(new bp7(activity, efVar, (byte) 0));
                    }
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new qg(vs7Var, (byte) 2));
                    return;
                }
                cn.g3(new lo7(pq7Var, vs7Var, activity, efVar, tL_error, eVar, tLMethod_channels_convertToGigagroup, (byte) 1));
                return;
            case 4:
                r18 r18Var = (r18) obj6;
                r18Var.getClass();
                cn.g3(new mq0((Object) r18Var, tL_error, (TLObject) obj5, (Object) tLObject, (Object) ((qp1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((xv1) obj), (byte) 9));
                return;
            case 5:
                cn.g3(new mq0(tLObject, (b69) obj6, (bl0) obj4, (dyc) ((g55) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                cn.g3(new mq0(tLObject, (b69) obj6, (bl0) obj4, (dyc) ((ej2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 11));
                return;
            case 7:
                final hqc hqcVar = (hqc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final fqc fqcVar = (fqc) obj3;
                final jv jvVar = (jv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hqcVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                jv jvVar2 = jvVar;
                                fqc fqcVar2 = fqcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                hqc hqcVar2 = hqcVar;
                                hqcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hqcVar2.getMessagesController().R1().k.h(storyItem2.dialogId, storyItem2);
                                        hqcVar2.O.remove(fqcVar2);
                                        jvVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hqcVar2.getMessagesController().R1().k.h(storyItem2.dialogId, storyItem2);
                                        hqcVar2.O.remove(fqcVar2);
                                        jvVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        cn.g3(new lo7(hqcVar, storyItem, str, tL_textWithEntities, arrayList.get(0), fqcVar, jvVar, (byte) 21));
                        return;
                    }
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        jv jvVar2 = jvVar;
                        fqc fqcVar2 = fqcVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        hqc hqcVar2 = hqcVar;
                        hqcVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                hqcVar2.getMessagesController().R1().k.h(storyItem2.dialogId, storyItem2);
                                hqcVar2.O.remove(fqcVar2);
                                jvVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                hqcVar2.getMessagesController().R1().k.h(storyItem2.dialogId, storyItem2);
                                hqcVar2.O.remove(fqcVar2);
                                jvVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new mq0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public lq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
