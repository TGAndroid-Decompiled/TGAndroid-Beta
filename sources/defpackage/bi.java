package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bi implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, nvb nvbVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = nvbVar;
    }

    @Override
    public final void onClick(android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi.onClick(android.view.View):void");
    }

    public bi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public bi(AtomicReference atomicReference, he0 he0Var, fp5 fp5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = he0Var;
        this.e = fp5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
