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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class hq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public hq0(w59 w59Var, yk0 yk0Var, jhe jheVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = w59Var;
        this.c = yk0Var;
        this.f = jheVar;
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
                an.h3(new iq0(tL_error, (oq0) obj6, tLObject, (List) obj5, (yk0) obj4, (oq0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                an.h3(new iq0(tL_error, (qhe) obj6, tLObject, (List) obj5, (yk0) obj4, (qhe) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                an.h3(new iq0((Object) ((wu6) obj6), tL_error, tLObject, (Object) ((Bundle) obj5), (Object) ((String) obj4), (Object) ((t63) obj3), (Object) ((TLRPC.TL_codeSettings) obj2), (Object) ((TLMethod) obj), (byte) 7));
                return;
            case 3:
                kq7 kq7Var = (kq7) obj6;
                Activity activity = (Activity) obj5;
                df dfVar = (df) obj4;
                rs7 rs7Var = (rs7) obj3;
                e eVar = (e) obj2;
                zxc zxcVar = (zxc) obj;
                kq7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        an.h3(new xo7(activity, dfVar, (byte) 0));
                    }
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new pg(rs7Var, (byte) 2));
                    return;
                }
                an.h3(new bo7(kq7Var, rs7Var, activity, dfVar, tL_error, eVar, zxcVar, (byte) 1));
                return;
            case 4:
                m18 m18Var = (m18) obj6;
                m18Var.getClass();
                an.h3(new iq0((Object) m18Var, tL_error, (TLObject) obj5, (Object) tLObject, (Object) ((kp1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((qv1) obj), (byte) 9));
                return;
            case 5:
                an.h3(new iq0(tLObject, (w59) obj6, (yk0) obj4, (jhe) ((b55) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                an.h3(new iq0(tLObject, (w59) obj6, (yk0) obj4, (jhe) ((vi2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 11));
                return;
            case 7:
                final l9e l9eVar = (l9e) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final j9e j9eVar = (j9e) obj3;
                final hv hvVar = (hv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                l9eVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                hv hvVar2 = hvVar;
                                j9e j9eVar2 = j9eVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                l9e l9eVar2 = l9eVar;
                                l9eVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        l9eVar2.P.remove(j9eVar2);
                                        hvVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        l9eVar2.P.remove(j9eVar2);
                                        hvVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        an.h3(new bo7(l9eVar, storyItem, str, tL_textWithEntities, arrayList.get(0), j9eVar, hvVar, (byte) 21));
                        return;
                    }
                }
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        hv hvVar2 = hvVar;
                        j9e j9eVar2 = j9eVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        l9e l9eVar2 = l9eVar;
                        l9eVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                l9eVar2.P.remove(j9eVar2);
                                hvVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                l9eVar2.P.remove(j9eVar2);
                                hvVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new iq0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public hq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
