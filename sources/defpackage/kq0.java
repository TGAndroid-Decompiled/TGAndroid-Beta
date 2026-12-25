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
public final class kq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public kq0(c59 c59Var, bl0 bl0Var, vwc vwcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = c59Var;
        this.c = bl0Var;
        this.f = vwcVar;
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
                cn.g3(new lq0(tL_error, (rq0) obj6, tLObject, (List) obj5, (bl0) obj4, (rq0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                cn.g3(new lq0(tL_error, (cxc) obj6, tLObject, (List) obj5, (bl0) obj4, (cxc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                cn.g3(new lq0((Object) ((av6) obj6), tL_error, tLObject, (Object) ((Bundle) obj5), (Object) ((String) obj4), (Object) ((z63) obj3), (Object) ((TLRPC.TL_codeSettings) obj2), (Object) ((TLMethod) obj), (byte) 7));
                return;
            case 3:
                cq7 cq7Var = (cq7) obj6;
                Activity activity = (Activity) obj5;
                ef efVar = (ef) obj4;
                hs7 hs7Var = (hs7) obj3;
                e eVar = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                cq7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        cn.g3(new oo7(activity, efVar, (byte) 0));
                    }
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new qg(hs7Var, (byte) 2));
                    return;
                }
                cn.g3(new xn7(cq7Var, hs7Var, activity, efVar, tL_error, eVar, tLMethod_channels_convertToGigagroup, (byte) 1));
                return;
            case 4:
                d18 d18Var = (d18) obj6;
                d18Var.getClass();
                cn.g3(new lq0((Object) d18Var, tL_error, (TLObject) obj5, (Object) tLObject, (Object) ((op1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((vv1) obj), (byte) 9));
                return;
            case 5:
                cn.g3(new lq0(tLObject, (c59) obj6, (bl0) obj4, (vwc) ((e55) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                cn.g3(new lq0(tLObject, (c59) obj6, (bl0) obj4, (vwc) ((cj2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 11));
                return;
            case 7:
                final yoc yocVar = (yoc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final woc wocVar = (woc) obj3;
                final jv jvVar = (jv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                yocVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                jv jvVar2 = jvVar;
                                woc wocVar2 = wocVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                yoc yocVar2 = yocVar;
                                yocVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        yocVar2.O.remove(wocVar2);
                                        jvVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        yocVar2.O.remove(wocVar2);
                                        jvVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        cn.g3(new xn7(yocVar, storyItem, str, tL_textWithEntities, arrayList.get(0), wocVar, jvVar, (byte) 21));
                        return;
                    }
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        jv jvVar2 = jvVar;
                        woc wocVar2 = wocVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        yoc yocVar2 = yocVar;
                        yocVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                yocVar2.O.remove(wocVar2);
                                jvVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                yocVar2.O.remove(wocVar2);
                                jvVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new lq0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public kq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
