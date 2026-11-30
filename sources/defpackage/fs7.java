package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fs7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fs7(uv8 uv8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = uv8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs7.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs7.run():void");
    }

    public fs7(ls7 ls7Var, ArrayList arrayList, ik6 ik6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = ls7Var;
        this.c = arrayList;
        this.e = ik6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public fs7(p49 p49Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = p49Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public fs7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
