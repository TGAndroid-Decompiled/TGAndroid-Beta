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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class ip0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ip0(ix8 ix8Var, fk0 fk0Var, w7f w7fVar, Activity activity, m8c m8cVar, List list, byte b) {
        this.a = b;
        this.e = ix8Var;
        this.c = fk0Var;
        this.f = w7fVar;
        this.d = activity;
        this.g = m8cVar;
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
                nm.h3(new lp0(tL_error, (rp0) obj6, tLObject, (List) obj5, (fk0) obj4, (rp0) obj3, (e) obj2, (q8c) obj, (byte) 1));
                return;
            case 1:
                nm.h3(new lp0(tL_error, (d8f) obj6, tLObject, (List) obj5, (fk0) obj4, (d8f) obj3, (e) obj2, (p8c) obj, (byte) 0));
                return;
            case 2:
                nm.h3(new lp0((oo6) obj6, tL_error, tLObject, (Bundle) obj5, (String) obj4, (bl2) obj3, (lxb) obj2, (TLMethod) obj, (byte) 7));
                return;
            case 3:
                gj7 gj7Var = (gj7) obj6;
                Activity activity = (Activity) obj5;
                ze zeVar = (ze) obj4;
                ol7 ol7Var = (ol7) obj3;
                e eVar = (e) obj2;
                cqd cqdVar = (cqd) obj;
                gj7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        nm.h3(new th7(activity, zeVar, (byte) 0));
                    }
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new rg(ol7Var, (byte) 2));
                    return;
                }
                nm.h3(new xg7(gj7Var, ol7Var, activity, zeVar, tL_error, eVar, cqdVar, (byte) 1));
                return;
            case 4:
                gu7 gu7Var = (gu7) obj6;
                gu7Var.getClass();
                nm.h3(new lp0(gu7Var, tL_error, (TLObject) obj5, tLObject, (zn1) obj4, (String) obj3, (ConnectionsManager) obj2, (bu1) obj, (byte) 9));
                return;
            case 5:
                nm.h3(new lp0(tLObject, (ix8) obj6, (fk0) obj4, (jg2) obj3, (Activity) obj2, (t8c) obj, (List) obj5, tL_error, (byte) 11));
                return;
            case 6:
                nm.h3(new lp0(tLObject, (ix8) obj6, (fk0) obj4, (a15) obj3, (Activity) obj2, (s8c) obj, (List) obj5, tL_error, (byte) 10));
                return;
            case 7:
                final i0f i0fVar = (i0f) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final g0f g0fVar = (g0f) obj3;
                final tu tuVar = (tu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                i0fVar.getClass();
                if (tLObject instanceof ied) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((ied) tLObject).result;
                    if (arrayList.size() <= 0) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                tu tuVar2 = tuVar;
                                g0f g0fVar2 = g0fVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                i0f i0fVar2 = i0fVar;
                                i0fVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        i0fVar2.P.remove(g0fVar2);
                                        tuVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        i0fVar2.P.remove(g0fVar2);
                                        tuVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        nm.h3(new xg7(i0fVar, storyItem, str, tL_textWithEntities, arrayList.get(0), g0fVar, tuVar, (byte) 21));
                        return;
                    }
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        tu tuVar2 = tuVar;
                        g0f g0fVar2 = g0fVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        i0f i0fVar2 = i0fVar;
                        i0fVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                i0fVar2.P.remove(g0fVar2);
                                tuVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                i0fVar2.P.remove(g0fVar2);
                                tuVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new lp0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (gqb) obj4, (rzc) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                return;
        }
    }

    public ip0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
