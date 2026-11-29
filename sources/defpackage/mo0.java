package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class mo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public mo0(kr8 kr8Var, gj0 gj0Var, kfc kfcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = kr8Var;
        this.c = gj0Var;
        this.f = kfcVar;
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
                hm.c3(new no0(tL_error, (to0) obj6, tLObject, (List) obj5, (gj0) obj4, (to0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                hm.c3(new no0(tL_error, (rfc) obj6, tLObject, (List) obj5, (gj0) obj4, (rfc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                ye7 ye7Var = (ye7) obj6;
                Activity activity = (Activity) obj5;
                ie ieVar = (ie) obj4;
                fh7 fh7Var = (fh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ye7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        hm.c3(new kd7(activity, ieVar, (byte) 0));
                    }
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new vf(fh7Var, (byte) 2));
                    return;
                }
                hm.c3(new vc7(ye7Var, fh7Var, activity, ieVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                hm.c3(new no0(tLObject, (kr8) obj6, (gj0) obj4, (kfc) ((ax4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 8));
                return;
            case 4:
                hm.c3(new no0(tLObject, (kr8) obj6, (gj0) obj4, (kfc) ((wf2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                final b8c b8cVar = (b8c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final z7c z7cVar = (z7c) obj3;
                final ju juVar = (ju) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                b8cVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                ju juVar2 = juVar;
                                z7c z7cVar2 = z7cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                b8c b8cVar2 = b8cVar;
                                b8cVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                        b8cVar2.K.remove(z7cVar2);
                                        juVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                        b8cVar2.K.remove(z7cVar2);
                                        juVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        hm.c3(new vc7(b8cVar, storyItem, str, tL_textWithEntities, arrayList.get(0), z7cVar, juVar, (byte) 22));
                        return;
                    }
                }
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        ju juVar2 = juVar;
                        z7c z7cVar2 = z7cVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        b8c b8cVar2 = b8cVar;
                        b8cVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                b8cVar2.K.remove(z7cVar2);
                                juVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                b8cVar2.K.remove(z7cVar2);
                                juVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new no0((UserInfoActivity) obj6, tL_error, (TLObject) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public mo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
