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
public final class uo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public uo0(xw8 xw8Var, pj0 pj0Var, zkc zkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = xw8Var;
        this.c = pj0Var;
        this.f = zkcVar;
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
                bm.f3(new vo0(tL_error, (bp0) obj6, tLObject, (List) obj5, (pj0) obj4, (bp0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                bm.f3(new vo0(tL_error, (glc) obj6, tLObject, (List) obj5, (pj0) obj4, (glc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                xi7 xi7Var = (xi7) obj6;
                Activity activity = (Activity) obj5;
                de deVar = (de) obj4;
                dl7 dl7Var = (dl7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                xi7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        bm.f3(new ih7(activity, deVar, (byte) 0));
                    }
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new pf(dl7Var, (byte) 2));
                    return;
                }
                bm.f3(new rg7(xi7Var, dl7Var, activity, deVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                nt7 nt7Var = (nt7) obj6;
                nt7Var.getClass();
                bm.f3(new vo0((Object) nt7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((bo1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((lu1) obj), (byte) 8));
                return;
            case 4:
                bm.f3(new vo0(tLObject, (xw8) obj6, (pj0) obj4, (zkc) ((kz4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                bm.f3(new vo0(tLObject, (xw8) obj6, (pj0) obj4, (zkc) ((pg2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final ndc ndcVar = (ndc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final ldc ldcVar = (ldc) obj3;
                final gu guVar = (gu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ndcVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                gu guVar2 = guVar;
                                ldc ldcVar2 = ldcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                ndc ndcVar2 = ndcVar;
                                ndcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        ndcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        ndcVar2.L.remove(ldcVar2);
                                        guVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        ndcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        ndcVar2.L.remove(ldcVar2);
                                        guVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        bm.f3(new rg7(ndcVar, storyItem, str, tL_textWithEntities, arrayList.get(0), ldcVar, guVar, (byte) 22));
                        return;
                    }
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        gu guVar2 = guVar;
                        ldc ldcVar2 = ldcVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        ndc ndcVar2 = ndcVar;
                        ndcVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                ndcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                ndcVar2.L.remove(ldcVar2);
                                guVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                ndcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                ndcVar2.L.remove(ldcVar2);
                                guVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new vo0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public uo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
