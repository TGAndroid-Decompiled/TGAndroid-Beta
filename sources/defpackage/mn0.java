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
public final class mn0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public mn0(ls8 ls8Var, gi0 gi0Var, ggc ggcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = ls8Var;
        this.c = gi0Var;
        this.f = ggcVar;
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
                hl.d3(new nn0(tL_error, (tn0) obj6, tLObject, (List) obj5, (gi0) obj4, (tn0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                hl.d3(new nn0(tL_error, (ngc) obj6, tLObject, (List) obj5, (gi0) obj4, (ngc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                ef7 ef7Var = (ef7) obj6;
                Activity activity = (Activity) obj5;
                id idVar = (id) obj4;
                mh7 mh7Var = (mh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ef7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        hl.d3(new qd7(activity, idVar, (byte) 0));
                    }
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new ue(mh7Var, (byte) 2));
                    return;
                }
                hl.d3(new bd7(ef7Var, mh7Var, activity, idVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                np7 np7Var = (np7) obj6;
                np7Var.getClass();
                hl.d3(new nn0((Object) np7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((rm1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((dt1) obj), (byte) 8));
                return;
            case 4:
                hl.d3(new nn0(tLObject, (ls8) obj6, (gi0) obj4, (ggc) ((ax4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                hl.d3(new nn0(tLObject, (ls8) obj6, (gi0) obj4, (ggc) ((af2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final y8c y8cVar = (y8c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final w8c w8cVar = (w8c) obj3;
                final jt jtVar = (jt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                y8cVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                jt jtVar2 = jtVar;
                                w8c w8cVar2 = w8cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                y8c y8cVar2 = y8cVar;
                                y8cVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        y8cVar2.K.remove(w8cVar2);
                                        jtVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        y8cVar2.K.remove(w8cVar2);
                                        jtVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        hl.d3(new bd7(y8cVar, storyItem, str, tL_textWithEntities, arrayList.get(0), w8cVar, jtVar, (byte) 22));
                        return;
                    }
                }
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        jt jtVar2 = jtVar;
                        w8c w8cVar2 = w8cVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        y8c y8cVar2 = y8cVar;
                        y8cVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                y8cVar2.K.remove(w8cVar2);
                                jtVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                y8cVar2.K.remove(w8cVar2);
                                jtVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new nn0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public mn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
