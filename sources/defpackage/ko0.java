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
public final class ko0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ko0(nv8 nv8Var, fj0 fj0Var, yjc yjcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = nv8Var;
        this.c = fj0Var;
        this.f = yjcVar;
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
                pl.e3(new lo0(tL_error, (ro0) obj6, tLObject, (List) obj5, (fj0) obj4, (ro0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                pl.e3(new lo0(tL_error, (fkc) obj6, tLObject, (List) obj5, (fj0) obj4, (fkc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                kh7 kh7Var = (kh7) obj6;
                Activity activity = (Activity) obj5;
                qd qdVar = (qd) obj4;
                rj7 rj7Var = (rj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                kh7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        pl.e3(new wf7(activity, qdVar, (byte) 0));
                    }
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new cf(rj7Var, (byte) 2));
                    return;
                }
                pl.e3(new gf7(kh7Var, rj7Var, activity, qdVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                bs7 bs7Var = (bs7) obj6;
                bs7Var.getClass();
                pl.e3(new lo0((Object) bs7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((qn1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((cu1) obj), (byte) 8));
                return;
            case 4:
                pl.e3(new lo0(tLObject, (nv8) obj6, (fj0) obj4, (yjc) ((az4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                pl.e3(new lo0(tLObject, (nv8) obj6, (fj0) obj4, (yjc) ((gg2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final ncc nccVar = (ncc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final lcc lccVar = (lcc) obj3;
                final wt wtVar = (wt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                nccVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                wt wtVar2 = wtVar;
                                lcc lccVar2 = lccVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                ncc nccVar2 = nccVar;
                                nccVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        nccVar2.L.remove(lccVar2);
                                        wtVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        nccVar2.L.remove(lccVar2);
                                        wtVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        pl.e3(new gf7(nccVar, storyItem, str, tL_textWithEntities, arrayList.get(0), lccVar, wtVar, (byte) 22));
                        return;
                    }
                }
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        wt wtVar2 = wtVar;
                        lcc lccVar2 = lccVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        ncc nccVar2 = nccVar;
                        nccVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                nccVar2.L.remove(lccVar2);
                                wtVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                nccVar2.L.remove(lccVar2);
                                wtVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new lo0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public ko0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
