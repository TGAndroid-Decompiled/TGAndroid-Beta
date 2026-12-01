package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ysb ysbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = ysbVar;
    }

    @Override
    public final void onClick(android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.onClick(android.view.View):void");
    }

    public mh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public mh(AtomicReference atomicReference, od0 od0Var, xn5 xn5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = od0Var;
        this.e = xn5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
