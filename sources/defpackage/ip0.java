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

    public ip0(zy8 zy8Var, fk0 fk0Var, nbf nbfVar, Activity activity, dbc dbcVar, List list, byte b) {
        this.a = b;
        this.e = zy8Var;
        this.c = fk0Var;
        this.f = nbfVar;
        this.d = activity;
        this.g = dbcVar;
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
                nm.h3(new lp0(tL_error, (rp0) obj6, tLObject, (List) obj5, (fk0) obj4, (rp0) obj3, (e) obj2, (hbc) obj, (byte) 1));
                return;
            case 1:
                nm.h3(new lp0(tL_error, (ubf) obj6, tLObject, (List) obj5, (fk0) obj4, (ubf) obj3, (e) obj2, (gbc) obj, (byte) 0));
                return;
            case 2:
                nm.h3(new lp0((jp6) obj6, tL_error, tLObject, (Bundle) obj5, (String) obj4, (cl2) obj3, (tzb) obj2, (TLMethod) obj, (byte) 7));
                return;
            case 3:
                mk7 mk7Var = (mk7) obj6;
                Activity activity = (Activity) obj5;
                ze zeVar = (ze) obj4;
                tm7 tm7Var = (tm7) obj3;
                e eVar = (e) obj2;
                xsd xsdVar = (xsd) obj;
                mk7Var.getClass();
                if (tL_error == null) {
                    if (activity != null) {
                        nm.h3(new yi7(activity, zeVar, (byte) 0));
                    }
                    mk7Var.d4((y1d) tLObject, false);
                    nm.h3(new rg(tm7Var, (byte) 2));
                    return;
                }
                nm.h3(new di7(mk7Var, tm7Var, activity, zeVar, tL_error, eVar, xsdVar, (byte) 1));
                return;
            case 4:
                ov7 ov7Var = (ov7) obj6;
                ov7Var.getClass();
                nm.h3(new lp0(ov7Var, tL_error, (TLObject) obj5, tLObject, (ao1) obj4, (String) obj3, (ConnectionsManager) obj2, (ev) obj, (byte) 9));
                return;
            case 5:
                nm.h3(new lp0(tLObject, (zy8) obj6, (fk0) obj4, (kg2) obj3, (Activity) obj2, (kbc) obj, (List) obj5, tL_error, (byte) 11));
                return;
            case 6:
                nm.h3(new lp0(tLObject, (zy8) obj6, (fk0) obj4, (b15) obj3, (Activity) obj2, (jbc) obj, (List) obj5, tL_error, (byte) 10));
                return;
            case 7:
                final x3f x3fVar = (x3f) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final v3f v3fVar = (v3f) obj3;
                final tu tuVar = (tu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                x3fVar.getClass();
                if (tLObject instanceof chd) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((chd) tLObject).result;
                    if (arrayList.size() <= 0) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r6;
                                tu tuVar2 = tuVar;
                                v3f v3fVar2 = v3fVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                x3f x3fVar2 = x3fVar;
                                x3fVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        x3fVar2.T.remove(v3fVar2);
                                        tuVar2.run();
                                        return;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        x3fVar2.T.remove(v3fVar2);
                                        tuVar2.run();
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        nm.h3(new di7(x3fVar, storyItem, str, tL_textWithEntities, arrayList.get(0), v3fVar, tuVar, (byte) 21));
                        return;
                    }
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r6;
                        tu tuVar2 = tuVar;
                        v3f v3fVar2 = v3fVar;
                        String str2 = str;
                        TL_stories.StoryItem storyItem2 = storyItem;
                        x3f x3fVar2 = x3fVar;
                        x3fVar2.getClass();
                        switch (b2) {
                            case 0:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                x3fVar2.T.remove(v3fVar2);
                                tuVar2.run();
                                return;
                            default:
                                storyItem2.translatedLng = str2;
                                storyItem2.translatedText = null;
                                x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                x3fVar2.T.remove(v3fVar2);
                                tuVar2.run();
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new lp0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (osb) obj4, (l2d) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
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
