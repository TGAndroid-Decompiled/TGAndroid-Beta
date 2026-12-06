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
public final class po0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public po0(sv8 sv8Var, kj0 kj0Var, fkc fkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = sv8Var;
        this.c = kj0Var;
        this.f = fkcVar;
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
                ul.e3(new qo0(tL_error, (wo0) obj6, tLObject, (List) obj5, (kj0) obj4, (wo0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                ul.e3(new qo0(tL_error, (mkc) obj6, tLObject, (List) obj5, (kj0) obj4, (mkc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                qh7 qh7Var = (qh7) obj6;
                Activity activity = (Activity) obj5;
                wd wdVar = (wd) obj4;
                xj7 xj7Var = (xj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                qh7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        ul.e3(new cg7(activity, wdVar, (byte) 0));
                    }
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new jf(xj7Var, (byte) 2));
                    return;
                }
                ul.e3(new lf7(qh7Var, xj7Var, activity, wdVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                hs7 hs7Var = (hs7) obj6;
                hs7Var.getClass();
                ul.e3(new qo0((Object) hs7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((wn1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((hu1) obj), (byte) 8));
                return;
            case 4:
                ul.e3(new qo0(tLObject, (sv8) obj6, (kj0) obj4, (fkc) ((gz4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                ul.e3(new qo0(tLObject, (sv8) obj6, (kj0) obj4, (fkc) ((lg2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final tcc tccVar = (tcc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final rcc rccVar = (rcc) obj3;
                final bu buVar = (bu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                tccVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                bu buVar2 = buVar;
                                rcc rccVar2 = rccVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                tcc tccVar2 = tccVar;
                                tccVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        tccVar2.L.remove(rccVar2);
                                        buVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        tccVar2.L.remove(rccVar2);
                                        buVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ul.e3(new lf7(tccVar, storyItem, str, tL_textWithEntities, arrayList.get(0), rccVar, buVar, (byte) 22));
                        return;
                    }
                }
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        bu buVar2 = buVar;
                        rcc rccVar2 = rccVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        tcc tccVar2 = tccVar;
                        tccVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                tccVar2.L.remove(rccVar2);
                                buVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                tccVar2.L.remove(rccVar2);
                                buVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new qo0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public po0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
