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
public final class jo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public jo0(fu8 fu8Var, ej0 ej0Var, iic iicVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = fu8Var;
        this.c = ej0Var;
        this.f = iicVar;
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
                ol.d3(new ko0(tL_error, (qo0) obj6, tLObject, (List) obj5, (ej0) obj4, (qo0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                ol.d3(new ko0(tL_error, (pic) obj6, tLObject, (List) obj5, (ej0) obj4, (pic) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                yg7 yg7Var = (yg7) obj6;
                Activity activity = (Activity) obj5;
                pd pdVar = (pd) obj4;
                fj7 fj7Var = (fj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                yg7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        ol.d3(new jf7(activity, pdVar, (byte) 0));
                    }
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new bf(fj7Var, (byte) 2));
                    return;
                }
                ol.d3(new ue7(yg7Var, fj7Var, activity, pdVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                fr7 fr7Var = (fr7) obj6;
                fr7Var.getClass();
                ol.d3(new ko0((Object) fr7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((qn1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((cu1) obj), (byte) 8));
                return;
            case 4:
                ol.d3(new ko0(tLObject, (fu8) obj6, (ej0) obj4, (iic) ((qy4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                ol.d3(new ko0(tLObject, (fu8) obj6, (ej0) obj4, (iic) ((gg2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final yac yacVar = (yac) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final wac wacVar = (wac) obj3;
                final vt vtVar = (vt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                yacVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                vt vtVar2 = vtVar;
                                wac wacVar2 = wacVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                yac yacVar2 = yacVar;
                                yacVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        yacVar2.K.remove(wacVar2);
                                        vtVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        yacVar2.K.remove(wacVar2);
                                        vtVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ol.d3(new ue7(yacVar, storyItem, str, tL_textWithEntities, arrayList.get(0), wacVar, vtVar, (byte) 22));
                        return;
                    }
                }
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        vt vtVar2 = vtVar;
                        wac wacVar2 = wacVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        yac yacVar2 = yacVar;
                        yacVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                yacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                yacVar2.K.remove(wacVar2);
                                vtVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                yacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                yacVar2.K.remove(wacVar2);
                                vtVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new ko0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
                return;
        }
    }

    public jo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
