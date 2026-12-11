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
public final class vo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public vo0(ow8 ow8Var, qj0 qj0Var, qkc qkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = ow8Var;
        this.c = qj0Var;
        this.f = qkcVar;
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
                am.f3(new wo0(tL_error, (cp0) obj6, tLObject, (List) obj5, (qj0) obj4, (cp0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                am.f3(new wo0(tL_error, (xkc) obj6, tLObject, (List) obj5, (qj0) obj4, (xkc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                li7 li7Var = (li7) obj6;
                Activity activity = (Activity) obj5;
                ce ceVar = (ce) obj4;
                qk7 qk7Var = (qk7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                li7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        am.f3(new vg7(activity, ceVar, (byte) 0));
                    }
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new of(qk7Var, (byte) 2));
                    return;
                }
                am.f3(new eg7(li7Var, qk7Var, activity, ceVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                bt7 bt7Var = (bt7) obj6;
                bt7Var.getClass();
                am.f3(new wo0((Object) bt7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((yn1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((iu1) obj), (byte) 8));
                return;
            case 4:
                am.f3(new wo0(tLObject, (ow8) obj6, (qj0) obj4, (qkc) ((iz4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                am.f3(new wo0(tLObject, (ow8) obj6, (qj0) obj4, (qkc) ((og2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final hdc hdcVar = (hdc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final fdc fdcVar = (fdc) obj3;
                final gu guVar = (gu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hdcVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                gu guVar2 = guVar;
                                fdc fdcVar2 = fdcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                hdc hdcVar2 = hdcVar;
                                hdcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        hdcVar2.L.remove(fdcVar2);
                                        guVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        hdcVar2.L.remove(fdcVar2);
                                        guVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        am.f3(new eg7(hdcVar, storyItem, str, tL_textWithEntities, arrayList.get(0), fdcVar, guVar, (byte) 22));
                        return;
                    }
                }
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        gu guVar2 = guVar;
                        fdc fdcVar2 = fdcVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        hdc hdcVar2 = hdcVar;
                        hdcVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                hdcVar2.L.remove(fdcVar2);
                                guVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                hdcVar2.L.remove(fdcVar2);
                                guVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new wo0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public vo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
