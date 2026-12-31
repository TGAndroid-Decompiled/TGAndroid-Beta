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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class bp0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public bp0(zt8 zt8Var, zj0 zj0Var, rjf rjfVar, Activity activity, h7c h7cVar, List list, byte b) {
        this.a = b;
        this.e = zt8Var;
        this.c = zj0Var;
        this.f = rjfVar;
        this.d = activity;
        this.g = h7cVar;
        this.b = list;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                pm.h3(new ep0(jxbVar, (kp0) obj6, tLObject, (List) obj5, (zj0) obj4, (kp0) obj3, (e) obj2, (l7c) obj, (byte) 1));
                return;
            case 1:
                pm.h3(new ep0(jxbVar, (yjf) obj6, tLObject, (List) obj5, (zj0) obj4, (yjf) obj3, (e) obj2, (k7c) obj, (byte) 0));
                return;
            case 2:
                pm.h3(new ep0((sl6) obj6, jxbVar, tLObject, (Bundle) obj5, (String) obj4, (oh2) obj3, (dub) obj2, (TLMethod) obj, (byte) 7));
                return;
            case 3:
                gg7 gg7Var = (gg7) obj6;
                Activity activity = (Activity) obj5;
                bf bfVar = (bf) obj4;
                ni7 ni7Var = (ni7) obj3;
                e eVar = (e) obj2;
                z1e z1eVar = (z1e) obj;
                gg7Var.getClass();
                if (jxbVar == null) {
                    if (activity != null) {
                        pm.h3(new te7(activity, bfVar, (byte) 0));
                    }
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new sg(ni7Var, (byte) 2));
                    return;
                }
                pm.h3(new yd7(gg7Var, ni7Var, activity, bfVar, jxbVar, eVar, z1eVar, (byte) 1));
                return;
            case 4:
                sca scaVar = (sca) obj6;
                scaVar.getClass();
                pm.h3(new ep0(scaVar, jxbVar, (TLObject) obj5, tLObject, (bn1) obj4, (String) obj3, (ConnectionsManager) obj2, (fv) obj, (byte) 9));
                return;
            case 5:
                pm.h3(new ep0(tLObject, (zt8) obj6, (zj0) obj4, (ye2) obj3, (Activity) obj2, (o7c) obj, (List) obj5, jxbVar, (byte) 11));
                return;
            case 6:
                pm.h3(new ep0(tLObject, (zt8) obj6, (zj0) obj4, (ly4) obj3, (Activity) obj2, (n7c) obj, (List) obj5, jxbVar, (byte) 10));
                return;
            case 7:
                final ecf ecfVar = (ecf) obj6;
                final e0d e0dVar = (e0d) obj5;
                final String str = (String) obj4;
                final qci qciVar = (qci) obj3;
                final uu uuVar = (uu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ecfVar.getClass();
                if (tLObject instanceof qpd) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((qpd) tLObject).result;
                    if (arrayList.size() <= 0) {
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                uu uuVar2 = uuVar;
                                qci qciVar2 = qciVar;
                                String str2 = str;
                                e0d e0dVar2 = e0dVar;
                                ecf ecfVar2 = ecfVar;
                                ecfVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        e0dVar2.translatedLng = str2;
                                        e0dVar2.translatedText = null;
                                        ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                        ecfVar2.T.remove(qciVar2);
                                        uuVar2.run();
                                        return;
                                    default:
                                        e0dVar2.translatedLng = str2;
                                        e0dVar2.translatedText = null;
                                        ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                        ecfVar2.T.remove(qciVar2);
                                        uuVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        pm.h3(new yd7(ecfVar, e0dVar, str, tL_textWithEntities, arrayList.get(0), qciVar, uuVar, (byte) 21));
                        return;
                    }
                }
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        uu uuVar2 = uuVar;
                        qci qciVar2 = qciVar;
                        String str2 = str;
                        e0d e0dVar2 = e0dVar;
                        ecf ecfVar2 = ecfVar;
                        ecfVar2.getClass();
                        switch (b2) {
                            case 0:
                                e0dVar2.translatedLng = str2;
                                e0dVar2.translatedText = null;
                                ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                ecfVar2.T.remove(qciVar2);
                                uuVar2.run();
                                return;
                            default:
                                e0dVar2.translatedLng = str2;
                                e0dVar2.translatedText = null;
                                ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                ecfVar2.T.remove(qciVar2);
                                uuVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new ep0((UserInfoActivity) obj6, jxbVar, (TLMethod) obj5, (elb) obj4, (t8d) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public bp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
