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

    public mn0(cr8 cr8Var, gi0 gi0Var, zec zecVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = cr8Var;
        this.c = gi0Var;
        this.f = zecVar;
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
                gl.d3(new nn0(tL_error, (tn0) obj6, tLObject, (List) obj5, (gi0) obj4, (tn0) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj, (byte) 0));
                return;
            case 1:
                gl.d3(new nn0(tL_error, (gfc) obj6, tLObject, (List) obj5, (gi0) obj4, (gfc) obj3, (e) obj2, (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj, (byte) 1));
                return;
            case 2:
                ce7 ce7Var = (ce7) obj6;
                Activity activity = (Activity) obj5;
                hd hdVar = (hd) obj4;
                jg7 jg7Var = (jg7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ce7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        gl.d3(new oc7(activity, hdVar, (byte) 0));
                    }
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new te(jg7Var, (byte) 2));
                    return;
                }
                gl.d3(new zb7(ce7Var, jg7Var, activity, hdVar, tL_error, eVar, tL_channels_convertToGigagroup, (byte) 1));
                return;
            case 3:
                go7 go7Var = (go7) obj6;
                go7Var.getClass();
                gl.d3(new nn0((Object) go7Var, tL_error, (TLObject) obj5, tLObject, (Object) ((rm1) obj4), (Object) ((String) obj3), (Object) ((ConnectionsManager) obj2), (Object) ((dt1) obj), (byte) 8));
                return;
            case 4:
                gl.d3(new nn0(tLObject, (cr8) obj6, (gi0) obj4, (zec) ((fw4) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGift) obj), (List) obj5, tL_error, (byte) 9));
                return;
            case 5:
                gl.d3(new nn0(tLObject, (cr8) obj6, (gi0) obj4, (zec) ((ze2) obj3), (Activity) obj2, (TLRPC.InputStorePaymentPurpose) ((TLRPC.TL_inputStorePaymentStarsGiveaway) obj), (List) obj5, tL_error, (byte) 10));
                return;
            case 6:
                final r7c r7cVar = (r7c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final p7c p7cVar = (p7c) obj3;
                final jt jtVar = (jt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                r7cVar.getClass();
                if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                jt jtVar2 = jtVar;
                                p7c p7cVar2 = p7cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                r7c r7cVar2 = r7cVar;
                                r7cVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        r7cVar2.K.remove(p7cVar2);
                                        jtVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        r7cVar2.K.remove(p7cVar2);
                                        jtVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        gl.d3(new zb7(r7cVar, storyItem, str, tL_textWithEntities, arrayList.get(0), p7cVar, jtVar, (byte) 22));
                        return;
                    }
                }
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        jt jtVar2 = jtVar;
                        p7c p7cVar2 = p7cVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        r7c r7cVar2 = r7cVar;
                        r7cVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                r7cVar2.K.remove(p7cVar2);
                                jtVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                r7cVar2.K.remove(p7cVar2);
                                jtVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new nn0((Object) ((UserInfoActivity) obj6), tL_error, (TLObject) obj5, (TLObject) ((TL_account.TL_birthday) obj4), (Object) ((TLRPC.UserFull) obj3), (Object) tLObject, (Object) ((int[]) obj2), (Object) ((ArrayList) obj), (byte) 11));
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
